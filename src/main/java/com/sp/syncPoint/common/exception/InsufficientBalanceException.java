package com.sp.syncPoint.common.exception;

/** Thrown when a wallet balance is too low for the request. */
public class InsufficientBalanceException extends RuntimeException {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}
