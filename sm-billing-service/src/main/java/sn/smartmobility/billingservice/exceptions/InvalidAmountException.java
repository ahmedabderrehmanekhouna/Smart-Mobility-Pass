package sn.smartmobility.billingservice.exceptions;

import org.springframework.http.HttpStatus;

import java.math.BigDecimal;

public class InvalidAmountException extends BusinessException {

    public InvalidAmountException(BigDecimal amount) {
        super(HttpStatus.BAD_REQUEST, "BIL_400 INVALID_AMOUNT",
                "Le montant doit être strictement positif (reçu : " + amount + ")");
    }
}
