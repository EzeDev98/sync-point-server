package com.sp.syncPoint.feature.passwordreset.enums;

/** Lifecycle states of a reset OTP or token. */
public enum PasswordResetStatus {
    ACTIVE,
    VERIFIED,
    EXPIRED,
    INVALIDATED
}
