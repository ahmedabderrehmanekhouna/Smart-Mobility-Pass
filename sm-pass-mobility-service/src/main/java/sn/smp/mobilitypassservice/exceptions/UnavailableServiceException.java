package sn.smp.mobilitypassservice.exceptions;

public class UnavailableServiceException extends RuntimeException {
    public UnavailableServiceException(String service) {
        super("Service indisponible ou en erreur : " + service);
    }
}
