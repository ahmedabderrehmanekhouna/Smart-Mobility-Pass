package sn.smartmobility.billingservice.exceptions;

import org.springframework.http.HttpStatus;

public class AccountNotActiveException extends BusinessException {

    public AccountNotActiveException(Long accountId, String status) {
        super(HttpStatus.FORBIDDEN, "BIL_403 ACCOUNT_NOT_ACTIVE",
                "Le compte d'id " + accountId + " n'est pas actif (statut : " + status + ")");
    }
}
