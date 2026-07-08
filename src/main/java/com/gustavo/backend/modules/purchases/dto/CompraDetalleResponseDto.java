package com.gustavo.backend.modules.purchases.dto;

import java.time.LocalDateTime;

public record CompraDetalleResponseDto(
        Integer id,
        Integer productoId,
        String productoNombre,
        Integer cantidadPedida,
        Integer cantidadRecibida,
        Long costoUnitario,
        String costoUnitarioDecimal,
        Boolean tieneGarantia,
        String documentoGarantia,
        Integer garantiaDias,
        LocalDateTime fechaVencGarantia
) {
}
