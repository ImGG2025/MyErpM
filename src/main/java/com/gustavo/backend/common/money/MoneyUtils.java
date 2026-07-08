package com.gustavo.backend.common.money;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class MoneyUtils {
    private static final BigDecimal CIEN = BigDecimal.valueOf(100);

    private MoneyUtils() {
    }

    public static Long decimalACentimos(BigDecimal monto) {
        if (monto == null) {
            return null;
        }
        return monto.multiply(CIEN)
                .setScale(0, RoundingMode.HALF_UP)
                .longValueExact();
    }

    public static BigDecimal centimosADecimal(Long centimos) {
        if (centimos == null) {
            return null;
        }
        return BigDecimal.valueOf(centimos)
                .divide(CIEN, 2, RoundingMode.UNNECESSARY);
    }

    public static String centimosAString(Long centimos) {
        BigDecimal monto = centimosADecimal(centimos);
        return monto == null ? null : monto.toPlainString();
    }
}
