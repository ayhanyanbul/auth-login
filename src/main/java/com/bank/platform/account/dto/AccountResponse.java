package com.bank.platform.account.dto;

import com.bank.platform.account.model.Account;
import com.bank.platform.account.model.AccountStatus;
import com.bank.platform.account.model.CurrencyCode;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record AccountResponse(
        UUID id,
        String iban,
        CurrencyCode currency,
        BigDecimal balance,
        AccountStatus status,
        Instant createdAt
) {
    public static AccountResponse from(Account account){
        return new AccountResponse(
                account.getId(),
                account.getIban(),
                account.getCurrency(),
                account.getBalance(),
                account.getStatus(),
                account.getCreatedAt()
        );
    }
}