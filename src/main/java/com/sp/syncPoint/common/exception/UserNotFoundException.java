package com.sp.syncPoint.common.exception;

/** Thrown when a user cannot be found. */
public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(String message) {
        super(message);
    }
}
