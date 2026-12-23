package sn.smartmobility.userservice.exceptions;

/** Email ou numéro de téléphone déjà utilisé. */
public class DuplicateUserException extends BusinessException {
    public DuplicateUserException(String message) { super(message); }
}
