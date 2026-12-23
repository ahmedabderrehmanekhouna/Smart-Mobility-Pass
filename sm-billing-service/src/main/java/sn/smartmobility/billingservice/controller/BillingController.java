package sn.smartmobility.billingservice.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.smartmobility.billingservice.dto.AccountRequest;
import sn.smartmobility.billingservice.dto.AccountResponse;
import sn.smartmobility.billingservice.dto.ApiResponse;
import sn.smartmobility.billingservice.dto.TransactionResponse;
import sn.smartmobility.billingservice.mapper.BillingMapper;
import sn.smartmobility.billingservice.service.BillingService;

import java.math.BigDecimal;

@RestController
@RequestMapping("/sm-billing-service")
public class BillingController {

    private final BillingService billingService;
    private final BillingMapper mapper;

    public BillingController(BillingService billingService, BillingMapper mapper) {
        this.billingService = billingService;
        this.mapper = mapper;
    }

    /** POST /sm-billing-service : cree un compte pour un utilisateur existant. */
    @PostMapping
    public ResponseEntity<ApiResponse> creerCompte(@Valid @RequestBody AccountRequest request) {
        billingService.creerCompte(mapper.toEntity(request));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse(201, "Account created successfully"));
    }

    /** PATCH /sm-billing-service/account/{id}/debit/{amount} : debite le compte. */
    @PatchMapping("/account/{id}/debit/{amount}")
    public ResponseEntity<TransactionResponse> debiter(@PathVariable("id") Long id,
                                                       @PathVariable("amount") BigDecimal amount) {
        return ResponseEntity.ok(mapper.toResponse(billingService.debiterCompte(id, amount)));
    }

    @GetMapping("/account/user/{userId}")
    public ResponseEntity<AccountResponse> getByUser(@PathVariable("userId") Long userId) {
        return ResponseEntity.ok(mapper.toResponse(billingService.trouverParUtilisateur(userId)));
    }
}
