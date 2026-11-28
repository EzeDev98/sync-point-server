package com.sp.syncPoint.common.exception;

/** Thrown when the maximum number of attempts is exceeded. */
public class MaxAttemptsExceededException extends RuntimeException {
    public MaxAttemptsExceededException(String message) {
        super(message);
    }
}
