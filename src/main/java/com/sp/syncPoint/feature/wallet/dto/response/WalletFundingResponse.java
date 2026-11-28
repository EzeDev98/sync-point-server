package com.sp.syncPoint.feature.wallet.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/** Response for wallet funding and withdrawal. */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WalletFundingResponse {
    private int statusCode;
    private String message;
    private BigDecimal amount;
    private String transactionRef;
}
