package com.sp.syncPoint.common.exception;

/** Thrown when a dependent service is unavailable. */
public class ServiceUnavailableException extends RuntimeException {
    public ServiceUnavailableException(String message) {
        super(message);
    }
}
