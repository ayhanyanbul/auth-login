package com.bank.platform.customer.error;

import com.bank.platform.common.error.ErrorCode;
import org.springframework.http.HttpStatus;

public enum CustomerErrorCode implements ErrorCode {

    CUSTOMER_NATIONAL_ID_IN_USE(HttpStatus.CONFLICT, "customer.nationalIdExists"),
    CUSTOMER_EMAIL_IN_USE(HttpStatus.CONFLICT, "customer.emailExists"),
    CUSTOMER_NOT_FOUND(HttpStatus.NOT_FOUND, "customer.notFound");

    private final HttpStatus status;
    private final String messageKey;

    CustomerErrorCode(HttpStatus status, String messageKey) {
        this.status = status;
        this.messageKey = messageKey;
    }

    @Override
    public HttpStatus status() { return status; }

    @Override
    public String messageKey() { return messageKey; }
}
