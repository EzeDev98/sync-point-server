package com.sp.syncPoint.feature.wallet.repository;

import com.sp.syncPoint.feature.wallet.model.WalletFundingRecord;
import org.springframework.data.jpa.repository.JpaRepository;

/** Repository for wallet funding records. */
public interface WalletFundingRecordRepository extends JpaRepository<WalletFundingRecord, Long> {
}
