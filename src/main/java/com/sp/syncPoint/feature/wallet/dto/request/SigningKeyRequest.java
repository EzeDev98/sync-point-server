package com.sp.syncPoint.feature.wallet.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Request body for registering a wallet signing key. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SigningKeyRequest {
    private String signingPublicKey;
}
