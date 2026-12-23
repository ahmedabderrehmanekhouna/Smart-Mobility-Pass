package sn.smartmobility.billingservice.exceptions;

import org.springframework.http.HttpStatus;

public class UnavailableServiceException extends BusinessException {

    public UnavailableServiceException(String serviceName) {
        super(HttpStatus.SERVICE_UNAVAILABLE, "BIL_503 SERVICE_UNAVAILABLE",
                "Impossible de joindre le microservice " + serviceName);
    }
}
