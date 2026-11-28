package com.sp.syncPoint.feature.pinreset.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Request body for starting a PIN reset. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PinResetRequestDto {
    private String phoneNumber;
}
