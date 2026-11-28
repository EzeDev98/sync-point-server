package com.sp.syncPoint.feature.session.service;


import com.sp.syncPoint.client.dto.response.LogoutResponse;

/** Operations for logging out. */
public interface LogoutService {
    LogoutResponse logout(String sessionId);
}
