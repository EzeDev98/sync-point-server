package com.sp.syncPoint.common.exception;

/** Thrown when a payment fails. */
public class PaymentFailedException extends RuntimeException {
    public PaymentFailedException(String message) {
        super(message);
    }
}
