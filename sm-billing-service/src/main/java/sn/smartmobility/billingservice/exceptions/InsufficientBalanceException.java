package sn.smartmobility.billingservice.exceptions;

import org.springframework.http.HttpStatus;

import java.math.BigDecimal;

public class InsufficientBalanceException extends BusinessException {

    public InsufficientBalanceException(Long accountId, BigDecimal balance, BigDecimal amount) {
        super(HttpStatus.BAD_REQUEST, "BIL_400 INSUFFICIENT_BALANCE",
                "Solde insuffisant sur le compte " + accountId
                        + " (solde : " + balance + ", montant demandé : " + amount + ")");
    }
}
