package com.sp.syncPoint.common.exception;

/** Thrown when the user already has an active session. */
public class ActiveSessionExistsException extends RuntimeException {
    public ActiveSessionExistsException(String message) {
        super(message);
    }
}
