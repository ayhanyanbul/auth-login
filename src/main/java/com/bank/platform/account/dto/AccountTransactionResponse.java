package com.bank.platform.account.dto;

import com.bank.platform.account.model.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record AccountTransactionResponse(
        UUID id,
        TransactionType type,
        BigDecimal amount,
        BigDecimal balanceAfter,
        String description,
        Instant createdAt
) {
    public static AccountTransactionResponse from(AccountTransaction tx) {
        return new AccountTransactionResponse(
                tx.getId(),
                tx.getType(),
                tx.getAmount(),
                tx.getBalanceAfter(),
                tx.getDescription(),
                tx.getCreatedAt());
    }
}