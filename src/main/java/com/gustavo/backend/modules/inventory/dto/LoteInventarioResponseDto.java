package com.gustavo.backend.modules.inventory.dto;

import java.time.LocalDateTime;

public record LoteInventarioResponseDto(
        Integer id,
        Integer productoId,
        String productoNombre,
        Integer sedeId,
        String sedeNombre,
        Integer ordenCompraDetalleId,
        Integer cantidadOriginal,
        Integer cantidadDisponible,
        Long costoUnitario,
        String costoUnitarioDecimal,
        LocalDateTime fechaIngreso
) {
}
