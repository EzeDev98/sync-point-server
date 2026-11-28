package com.sp.syncPoint.feature.wallet.service;
import com.sp.syncPoint.feature.user.model.User;

/** Operations for creating a user's wallet. */
public interface WalletProvisioningService {
    void setupWallet(User user);
}
