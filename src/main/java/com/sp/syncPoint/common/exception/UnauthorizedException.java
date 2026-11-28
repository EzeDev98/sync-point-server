package com.sp.syncPoint.common.exception;

import lombok.Getter;

/** Thrown when the caller is not authorised. */
@Getter
public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String message) {
        super(message);
    }
}
