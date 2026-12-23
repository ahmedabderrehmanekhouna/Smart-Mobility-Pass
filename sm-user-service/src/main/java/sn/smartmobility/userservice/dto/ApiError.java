package sn.smartmobility.userservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;
import java.util.List;

public record ApiError(
        @JsonProperty("status_code") int statusCode,
        String message,
        List<String> details,
        LocalDateTime timestamp
) {
    public static ApiError of(int status, String message, List<String> details) {
        return new ApiError(status, message, details, LocalDateTime.now());
    }
}
