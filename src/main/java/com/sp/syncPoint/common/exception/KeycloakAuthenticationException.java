package com.sp.syncPoint.common.exception;

/** Thrown when token authentication fails. */
public class KeycloakAuthenticationException extends RuntimeException {
    public KeycloakAuthenticationException(String message, Throwable cause) {
        super(message, cause);
    }
}
