package com.bank.platform.common.error;

/** İş kuralı hataları; HTTP durumu ve mesaj {@link ErrorCode} üzerinden gelir. */
public class ApiException extends RuntimeException {

    private final transient ErrorCode errorCode;
    private final transient Object[] args;

    public ApiException(ErrorCode errorCode, Object... args) {
        super(errorCode.name());
        this.errorCode = errorCode;
        this.args = args;
    }

    public ErrorCode getErrorCode() { return errorCode; }

    public Object[] getArgs() { return args; }
}
