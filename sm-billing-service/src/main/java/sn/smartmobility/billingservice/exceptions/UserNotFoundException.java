package sn.smartmobility.billingservice.exceptions;

import org.springframework.http.HttpStatus;

public class UserNotFoundException extends BusinessException {

    public UserNotFoundException(Long userId) {
        super(HttpStatus.NOT_FOUND, "USR_404",
                "L'utilisateur d'id " + userId + " n'a pas été trouvé!");
    }
}
