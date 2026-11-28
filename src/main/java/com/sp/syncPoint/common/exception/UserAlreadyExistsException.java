package com.sp.syncPoint.common.exception;

/** Thrown when a user already exists. */
public class UserAlreadyExistsException extends RuntimeException{
    public UserAlreadyExistsException(String message) {
        super(message);
    }
}
