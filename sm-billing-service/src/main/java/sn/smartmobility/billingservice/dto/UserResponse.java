package sn.smartmobility.billingservice.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Representation d'un utilisateur renvoye par sm-user-service.
 * Les champs inconnus (ex. password) sont ignores.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record UserResponse(
        Long id,
        String lastname,
        String firstname,
        String phonenumber,
        String email,
        String role
) {
}
