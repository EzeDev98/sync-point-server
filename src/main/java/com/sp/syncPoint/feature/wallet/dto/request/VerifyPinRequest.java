package com.sp.syncPoint.feature.wallet.dto.request;

import lombok.Getter;
import lombok.Setter;

/** Request body for verifying a wallet PIN. */
@Getter
@Setter
public class VerifyPinRequest {
    private String walletId;
    private String unverifiedPin;
}
