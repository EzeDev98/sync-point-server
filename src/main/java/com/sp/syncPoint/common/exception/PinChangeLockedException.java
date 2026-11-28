package com.sp.syncPoint.common.exception;

import lombok.Getter;

/** Thrown when PIN changes are locked after too many attempts. */
@Getter
public class PinChangeLockedException extends RuntimeException {
    private final long remainingMinutes;

    public PinChangeLockedException(String message, long remainingMinutes) {
        super(message);
        this.remainingMinutes = remainingMinutes;
    }
}
