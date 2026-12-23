package sn.smartmobility.userservice.exceptions;

public class UserNotFoundException extends BusinessException {
    public UserNotFoundException(Long id) {
        super("Aucun utilisateur ne correspond à l'identifiant " + id);
    }
}
