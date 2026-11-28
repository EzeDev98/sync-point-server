package com.sp.syncPoint.common.money;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Precision, scale and rounding rules for monetary values. */
public class MoneyConfig {

    public static final int MONETARY_PRECISION = 15;
    public static final int MONETARY_SCALE = 2;
    public static final RoundingMode MONETARY_ROUNDING = RoundingMode.HALF_UP;
    private static final BigDecimal ZERO = BigDecimal.ZERO;
}
