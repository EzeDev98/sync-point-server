package com.sp.syncPoint.feature.transaction.service;

import com.sp.syncPoint.feature.transaction.dto.SyncTransactionRequest;
import com.sp.syncPoint.common.response.BaseResponse;

import java.util.List;

/** Operations for syncing offline transfers. */
public interface TransactionSyncService {
    BaseResponse syncTransactions(List<SyncTransactionRequest> requests);
}
