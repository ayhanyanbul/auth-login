package com.bank.platform.common;

public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String messageKey) {
        super(messageKey);
    }
}
