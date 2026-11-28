package com.sp.syncPoint.feature.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Request body for the full data wipe. */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WipeRequest {

    private String confirmation;

    private Boolean includeSystemWallet;
}
