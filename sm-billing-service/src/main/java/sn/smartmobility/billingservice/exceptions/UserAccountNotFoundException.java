package sn.smartmobility.billingservice.exceptions;

import org.springframework.http.HttpStatus;

public class UserAccountNotFoundException extends BusinessException {
    public UserAccountNotFoundException(Long userId) {
        super(HttpStatus.NOT_FOUND, "BIL_404 ACCOUNT_NOT_FOUND",
                "Aucun compte trouvé pour l'utilisateur d'id " + userId);
    }
}