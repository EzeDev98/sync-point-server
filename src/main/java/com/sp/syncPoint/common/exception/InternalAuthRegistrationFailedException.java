package com.sp.syncPoint.common.exception;

/** Thrown when internal-auth rejects a registration. */
public class InternalAuthRegistrationFailedException extends RuntimeException {

    public InternalAuthRegistrationFailedException(String message) {
        super(message);
    }
}
