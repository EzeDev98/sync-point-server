package com.sp.syncPoint.feature.session.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Request body for a session invalidation pushed by internal-auth. */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SessionInvalidateRequest {

    private String username;
}
