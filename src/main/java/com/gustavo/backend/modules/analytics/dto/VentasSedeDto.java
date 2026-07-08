package com.gustavo.backend.modules.analytics.dto;

public record VentasSedeDto(
        Integer sedeId,
        String sedeNombre,
        Long montoTotal,
        String montoTotalDecimal
) {
}
