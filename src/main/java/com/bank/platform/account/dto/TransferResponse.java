package com.bank.platform.account.dto;

import com.bank.platform.account.model.CurrencyCode;
import com.bank.platform.account.model.Transfer;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record TransferResponse(
        UUID id,
        BigDecimal amount,
        CurrencyCode currency,
        String description,
        Instant createdAt
) {

    public static TransferResponse from(Transfer t) {
        return new TransferResponse(
            t.getId(),
            t.getAmount(),
            t.getCurrency(),
            t.getDescription(),
            t.getCreatedAt());
    }
}