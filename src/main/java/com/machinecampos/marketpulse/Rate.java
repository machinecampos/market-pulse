package com.machinecampos.marketpulse;

import java.math.BigDecimal;
import java.time.Instant;

public record Rate(
        String symbol,
        String name,
        BigDecimal value,
        Instant collectedAt,
        boolean sample) {
}
