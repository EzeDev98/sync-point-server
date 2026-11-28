package com.sp.syncPoint.common.exception;

/** Base exception carrying an HTTP status for API errors. */
public class CustomApiException extends RuntimeException {

    public CustomApiException(String message, Throwable cause) {
        super(message, cause);
    }
}
