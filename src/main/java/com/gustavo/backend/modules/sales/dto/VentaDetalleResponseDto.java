package com.gustavo.backend.modules.sales.dto;

public record VentaDetalleResponseDto(
        Integer id,
        Integer productoId,
        String productoNombre,
        Integer cantidad,
        Integer cantidadDevuelta,
        Long precioUnitario,
        String precioUnitarioDecimal,
        Long subtotal,
        String subtotalDecimal
) {
}
