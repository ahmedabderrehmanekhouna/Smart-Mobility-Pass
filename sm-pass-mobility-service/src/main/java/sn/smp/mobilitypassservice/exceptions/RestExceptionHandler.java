package sn.smp.mobilitypassservice.exceptions;

import sn.smp.mobilitypassservice.dto.ApiMessage;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class RestExceptionHandler {
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiMessage> business(BusinessException e) {
        return ResponseEntity.status(e.getStatus())
                .body(new ApiMessage(e.getStatus().value(), e.getMessage()));
    }

    @ExceptionHandler(UnavailableServiceException.class)
    public ResponseEntity<ApiMessage> unavailable(UnavailableServiceException e) {
        return ResponseEntity.status(503).body(new ApiMessage(503, e.getMessage()));
    }
}
