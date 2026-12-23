package sn.smp.mobilitypassservice.service;

import sn.smp.mobilitypassservice.dto.PassRequest;
import sn.smp.mobilitypassservice.entity.*;
import sn.smp.mobilitypassservice.exceptions.*;
import sn.smp.mobilitypassservice.proxy.*;
import sn.smp.mobilitypassservice.repository.MobilityPassRepository;
import feign.FeignException;
import io.github.resilience4j.retry.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.function.Supplier;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class MobilityPassService {
    private final MobilityPassRepository repository;
    private final UserProxy userProxy;
    private final BillingProxy billingProxy;
    private final Retry userRetry;
    private final Retry billingRetry;

    public MobilityPassService(MobilityPassRepository repository, UserProxy userProxy,
                               BillingProxy billingProxy, RetryRegistry registry) {
        this.repository = repository;
        this.userProxy = userProxy;
        this.billingProxy = billingProxy;
        this.userRetry = registry.retry("userService");
        this.billingRetry = registry.retry("billingService");
    }

    public MobilityPass create(PassRequest request) {
        if (request.userId() == null || request.passType() == null
                || request.validity() == null || request.validity() <= 0) {
            throw error(HttpStatus.BAD_REQUEST, "userId, passType et validity (> 0) sont obligatoires");
        }
        call(userRetry, "sm-user-service", "Utilisateur introuvable",
                () -> userProxy.getUserById(request.userId()));
        checkNoActivePass(request.userId(), request.passType());

        var account = call(billingRetry, "sm-billing-service", "Compte introuvable",
                () -> billingProxy.getAccountByUser(request.userId()));
        if (!"ACTIVE".equalsIgnoreCase(account.status())) {
            throw error(HttpStatus.CONFLICT, "Le compte n'est pas actif");
        }
        BigDecimal price = price(request.passType(), request.validity());
        if (account.balance().compareTo(price) < 0) {
            throw error(HttpStatus.CONFLICT, "Solde insuffisant");
        }
        // Pas de retry sur le débit : risque de débiter deux fois
        try {
            billingProxy.debit(account.id(), price);
        } catch (FeignException e) {
            if (e.status() >= 400 && e.status() < 500) {
                throw error(HttpStatus.CONFLICT, "Débit refusé par sm-billing-service");
            }
            throw new UnavailableServiceException("sm-billing-service (débit)");
        }
        return repository.save(new MobilityPass(
                request.userId(), request.passType(), request.validity(), price));
    }

    public MobilityPass find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> error(HttpStatus.NOT_FOUND, "Pass introuvable : " + id));
    }

    public void changeStatus(Long id, PassStatus status) {
        MobilityPass pass = find(id);
        if (pass.getStatus() == status) {
            throw error(HttpStatus.CONFLICT, "Le pass a déjà le statut " + status);
        }
        if (status == PassStatus.ACTIVE) {
            if (pass.getExpirationDate().isBefore(LocalDate.now())) {
                throw error(HttpStatus.CONFLICT, "Pass expiré");
            }
            checkNoActivePass(pass.getUserId(), pass.getPassType());
        }
        pass.setStatus(status);
        repository.save(pass);
    }

    private void checkNoActivePass(Long userId, PassType type) {
        if (repository.existsByUserIdAndPassTypeAndStatusAndExpirationDateGreaterThanEqual(
                userId, type, PassStatus.ACTIVE, LocalDate.now())) {
            throw error(HttpStatus.CONFLICT, "Un pass " + type + " actif existe déjà");
        }
    }

    // Tarif journalier (FCFA), remise de 10 % à partir de 30 jours
    private BigDecimal price(PassType type, int days) {
        int daily = switch (type) {
            case STANDARD -> 500;
            case PREMIUM -> 800;
            case STUDENT -> 300;
        };
        BigDecimal total = BigDecimal.valueOf((long) daily * days);
        return days >= 30 ? total.multiply(new BigDecimal("0.90")) : total;
    }

    private <T> T call(Retry retry, String service, String notFound, Supplier<T> supplier) {
        return retry.executeSupplier(() -> {
            try {
                return supplier.get();
            } catch (FeignException.NotFound e) {
                throw error(HttpStatus.NOT_FOUND, notFound);
            } catch (FeignException e) {
                throw new UnavailableServiceException(service);
            }
        });
    }

    private BusinessException error(HttpStatus status, String message) {
        return new BusinessException(status, message);
    }
}
