package com.sp.syncPoint.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/** Thrown when a new PIN matches the current one. */
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class PinReuseException extends RuntimeException {
    public PinReuseException(String message) {
        super(message);
    }
}
