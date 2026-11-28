package com.sp.syncPoint.feature.wallet.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Request body for setting a wallet PIN. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SetPinRequest {
    private String phoneNumber;
    private String pin;
    private String confirmNewPin;
}
