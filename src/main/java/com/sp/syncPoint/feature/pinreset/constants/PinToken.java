package com.sp.syncPoint.feature.pinreset.constants;

import lombok.Getter;
import lombok.Setter;
/** Reset token settings for the PIN reset flow. */
@Getter
@Setter
public class PinToken {
    private int expirationMinutes = 10;
}
