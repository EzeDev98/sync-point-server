package com.sp.syncPoint.common.exception;

/** Thrown when a transaction balance cannot be retrieved. */
public class FailedToRetrieveTransactionBalanceException extends RuntimeException {
    public FailedToRetrieveTransactionBalanceException(String message) {
        super(message);
    }
}
