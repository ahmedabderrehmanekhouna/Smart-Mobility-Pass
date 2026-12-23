package sn.smartmobility.billingservice.dto;

import sn.smartmobility.billingservice.entity.AccountStatus;

import java.math.BigDecimal;

public record AccountResponse(Long id, Long userId, BigDecimal balance, AccountStatus status) {
}
