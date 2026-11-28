package com.sp.syncPoint.feature.wallet.service;

import com.sp.syncPoint.common.response.BaseResponse;

/** Operations for registering a wallet signing key. */
public interface WalletSigningKeyService {

    BaseResponse registerSigningKey(String signingPublicKey);
}
