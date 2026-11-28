package com.sp.syncPoint.feature.transaction.enums;

/** Kinds of transaction recorded by SyncPoint. */
public enum TransactionType {
    P2P_TRANSFER,
    WITHDRAWAL,
    DEPOSIT,
    REFUND,
    PAYMENT,
    SYSTEM_CAPITALIZATION,
    WALLET_CAPITALIZATION,
    OFFLINE_WALLET_FUNDING,
    ONLINE_WALLET_FUNDING
}
