package com.sp.syncPoint.common.exception;

/** Thrown when the system wallet cannot fund a request. */
public class SystemWalletInsufficientBalanceException extends RuntimeException {
    public SystemWalletInsufficientBalanceException(String message) {
        super(message);
    }
}
