package com.sp.syncPoint.client.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Request asking internal-auth to wipe SyncPoint's tenant data. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TenantWipeRequest {
    private String appId;
    private String confirmation;
}
