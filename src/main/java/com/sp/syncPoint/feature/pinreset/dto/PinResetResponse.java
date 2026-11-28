package com.sp.syncPoint.feature.pinreset.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Response for PIN reset requests. */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PinResetResponse {
    private String message;
    private int statusCode;
}
