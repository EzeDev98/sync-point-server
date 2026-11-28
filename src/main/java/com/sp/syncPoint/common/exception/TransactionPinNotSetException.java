package com.sp.syncPoint.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/** Thrown when a wallet has no transaction PIN. */
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class TransactionPinNotSetException extends RuntimeException {
    public TransactionPinNotSetException(String message) {
        super(message);
    }
}
