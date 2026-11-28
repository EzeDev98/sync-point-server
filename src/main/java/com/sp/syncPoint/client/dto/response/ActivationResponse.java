package com.sp.syncPoint.client.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Internal-auth response for activation and phone verification. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ActivationResponse {
    private String message;
}
