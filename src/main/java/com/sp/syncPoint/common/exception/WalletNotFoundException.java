package com.sp.syncPoint.common.exception;

/** Thrown when a wallet cannot be found. */
public class WalletNotFoundException extends RuntimeException{
    public WalletNotFoundException(String message) {
        super(message);
    }
}
