package com.gustavo.backend.modules.inventory.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record LoteInventarioRequestDto(
        @NotNull(message = "El producto es obligatorio")
        Integer productoId,
        @NotNull(message = "La sede es obligatoria")
        Integer sedeId,
        Integer ordenCompraDetalleId,
        @NotNull(message = "La cantidad original es obligatoria")
        @Positive(message = "La cantidad original debe ser mayor a cero")
        Integer cantidadOriginal,
        @NotNull(message = "La cantidad disponible es obligatoria")
        @PositiveOrZero(message = "La cantidad disponible no puede ser negativa")
        Integer cantidadDisponible,
        @NotNull(message = "El costo unitario es obligatorio")
        @PositiveOrZero(message = "El costo unitario no puede ser negativo")
        Long costoUnitario
) {
}
