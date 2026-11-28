package com.sp.syncPoint.common.exception;

/** Thrown when no transactions are found. */
public class TransactionsNotFoundException extends RuntimeException{
    public TransactionsNotFoundException(String message) {
        super(message);
    }
}
