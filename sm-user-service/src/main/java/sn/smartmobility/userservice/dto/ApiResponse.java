package sn.smartmobility.userservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/** Format de réponse imposé par la spec : { "status_code": 201, "message": "User created" } */
public record ApiResponse(
        @JsonProperty("status_code") int statusCode,
        String message
) {}
