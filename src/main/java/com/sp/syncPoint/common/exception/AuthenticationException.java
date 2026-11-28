package com.sp.syncPoint.common.exception;

/** Thrown when authentication fails. */
public class AuthenticationException extends RuntimeException{
    public AuthenticationException(String message) {
        super(message);
    }
}
