package com.sp.syncPoint.common.exception;

import lombok.Getter;

/** Thrown when a resource already exists. */
@Getter
public class AlreadyExistException extends RuntimeException {

    public AlreadyExistException(String message) {
        super(message);
    }
}
