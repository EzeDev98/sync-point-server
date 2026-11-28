package com.sp.syncPoint.client.dto.response;

import lombok.Data;
import lombok.NoArgsConstructor;

/** Session status returned by internal-auth. */
@Data
@NoArgsConstructor
public class SessionStatusResponse {
    private boolean active;
}
