package com.sp.syncPoint.common.support;


import com.sp.syncPoint.feature.wallet.model.Wallet;

/** Shared lookups for wallets and users. */
public interface EntityUtilityService {

    Wallet fetchWallet(String walletId);
    boolean existByPhoneNumber(String phoneNumber);
}
