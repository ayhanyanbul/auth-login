package com.bank.platform.account.error;

import com.bank.platform.common.error.ErrorCode;
import org.springframework.http.HttpStatus;

public enum AccountErrorCode implements ErrorCode {

    ACCOUNT_NOT_FOUND(HttpStatus.NOT_FOUND, "account.notFound"),
    ACCOUNT_IBAN_IN_USE(HttpStatus.CONFLICT, "account.accountIbanInUse"),
    ACCOUNT_NOT_ACTIVE(HttpStatus.CONFLICT, "account.notActive"),
    INSUFFICIENT_BALANCE(HttpStatus.CONFLICT, "account.insufficientBalance"),
    SAME_ACCOUNT_TRANSFER(HttpStatus.BAD_REQUEST, "account.sameAccountTransfer"),
    CURRENCY_MISMATCH(HttpStatus.CONFLICT, "account.currencyMismatch"),
    IDEMPOTENCY_KEY_REUSED(HttpStatus.CONFLICT, "account.idempotencyKeyReused");

    private final HttpStatus status;
    private final String messageKey;

    AccountErrorCode(HttpStatus status, String messageKey){
        this.status = status;
        this.messageKey = messageKey;
    }

    @Override
    public HttpStatus status(){
        return status;
    }

    @Override
    public String messageKey(){
        return  messageKey;
    }
}
