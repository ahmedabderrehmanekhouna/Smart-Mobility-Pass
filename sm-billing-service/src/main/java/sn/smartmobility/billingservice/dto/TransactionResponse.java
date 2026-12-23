package sn.smartmobility.billingservice.dto;

import sn.smartmobility.billingservice.entity.TransactionStatus;
import sn.smartmobility.billingservice.entity.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionResponse(
        Long id,
        BigDecimal amount,
        TransactionType type,
        TransactionStatus statut,
        LocalDateTime date,
        AccountResponse account
) {
}
