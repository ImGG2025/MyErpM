package com.gustavo.backend.modules.reservations.dto;

public record ReservaDetalleResponseDto(
        Integer id,
        Integer productoId,
        String productoNombre,
        String nombreManual,
        Integer cantidad,
        Long precioUnitario,
        String precioUnitarioDecimal,
        Long subtotal,
        String subtotalDecimal,
        String series,
        String syncStatus
) {
}
