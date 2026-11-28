package com.sp.syncPoint.feature.auth.service;

import com.sp.syncPoint.client.dto.response.LoginResponse;

/** Operations for refreshing access tokens. */
public interface AuthService {
    LoginResponse refreshAccessToken(String refreshToken);
}
