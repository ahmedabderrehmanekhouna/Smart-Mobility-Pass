package sn.smartmobility.billingservice.service;

import feign.FeignException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.smartmobility.billingservice.entity.Account;
import sn.smartmobility.billingservice.entity.AccountStatus;
import sn.smartmobility.billingservice.entity.Transaction;
import sn.smartmobility.billingservice.entity.TransactionStatus;
import sn.smartmobility.billingservice.entity.TransactionType;
import sn.smartmobility.billingservice.exceptions.*;
import sn.smartmobility.billingservice.proxy.UserProxy;
import sn.smartmobility.billingservice.repository.AccountRepository;
import sn.smartmobility.billingservice.repository.TransactionRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import io.github.resilience4j.retry.Retry;
import io.github.resilience4j.retry.RetryRegistry;
@Service
@Transactional
public class BillingService {

    private static final String USER_SERVICE = "sm-user-service";

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final UserProxy userProxy;
    private final Retry userServiceRetry;



    public BillingService(AccountRepository accountRepository,
                          TransactionRepository transactionRepository,
                          UserProxy userProxy,
                          RetryRegistry retryRegistry) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.userProxy = userProxy;
        this.userServiceRetry = retryRegistry.retry("userService");
    }
    /** Cree un compte pour un utilisateur existant (verifie aupres de sm-user-service). */
    public Account creerCompte(Account account) {
        verifierExistenceUtilisateur(account.getUserId());
        return accountRepository.save(account);
    }

    /** Debite un compte et enregistre la transaction. */
    public Transaction debiterCompte(Long accountId, BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new InvalidAmountException(amount);
        }

        Account account = accountRepository.findByIdForUpdate(accountId)
                .orElseThrow(() -> new AccountNotFoundException(accountId));

        verifierExistenceUtilisateur(account.getUserId());

        if (account.getStatus() != AccountStatus.ACTIVE) {
            throw new AccountNotActiveException(accountId, account.getStatus().name());
        }
        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException(accountId, account.getBalance(), amount);
        }

        account.setBalance(account.getBalance().subtract(amount));
        accountRepository.save(account);

        Transaction transaction = new Transaction(
                account, amount, TransactionType.DEBIT, TransactionStatus.SUCCESS, LocalDateTime.now());
        return transactionRepository.save(transaction);
    }



    private void verifierExistenceUtilisateur(Long id) {
        userServiceRetry.executeRunnable(() -> {
            try {
                userProxy.getUserById(id);
            } catch (FeignException.NotFound e) {
                throw new UserNotFoundException(id);
            } catch (FeignException e) {
                throw new UnavailableServiceException("sm-user-service");
            }
        });
    }

    public Account trouverParUtilisateur(Long userId) {
        return accountRepository.findFirstByUserId(userId)
                .orElseThrow(() -> new UserAccountNotFoundException(userId));
    }
}
