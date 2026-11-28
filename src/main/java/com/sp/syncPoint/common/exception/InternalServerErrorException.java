package com.sp.syncPoint.common.exception;

/** Thrown for unexpected server-side failures. */
public class InternalServerErrorException extends RuntimeException {
    public InternalServerErrorException(String message, Throwable cause) {
        super(message, cause);
    }
}
