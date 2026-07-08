package com.gustavo.backend.modules.analytics.dto;

public record TopProductoDto(
        Integer productoId,
        String sku,
        String productoNombre,
        Long cantidadVendida,
        Long montoTotal,
        String montoTotalDecimal
) {
}
