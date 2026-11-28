package com.sp.syncPoint.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/** Thrown when a wallet PIN is incorrect. */
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class IncorrectPinException extends IllegalArgumentException{
    public IncorrectPinException(String message) {
        super(message);
    }
}
