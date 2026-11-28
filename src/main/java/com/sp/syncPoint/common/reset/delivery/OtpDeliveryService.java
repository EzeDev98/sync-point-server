package com.sp.syncPoint.common.reset.delivery;

/** Abstraction for delivering an OTP to a phone number. */
public interface OtpDeliveryService {
    void sendResetOtp(String phoneNumber, String otp);
}
