package sn.smartmobility.billingservice.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import sn.smartmobility.billingservice.entity.AccountStatus;

import java.math.BigDecimal;

public record AccountRequest(
        @NotNull(message = "userId est obligatoire") Long userId,
        @NotNull(message = "balance est obligatoire")
        @DecimalMin(value = "0.0", message = "balance ne peut pas etre negatif") BigDecimal balance,
        @NotNull(message = "status est obligatoire") AccountStatus status
) {
}
