package sn.smartmobility.billingservice.exceptions;

import org.springframework.http.HttpStatus;

public class AccountNotFoundException extends BusinessException {

    public AccountNotFoundException(Long accountId) {
        super(HttpStatus.NOT_FOUND, "BIL_404 ACCOUNT_NOT_FOUND",
                "Le compte d'id " + accountId + " n'a pas été trouvé!");
    }
}
