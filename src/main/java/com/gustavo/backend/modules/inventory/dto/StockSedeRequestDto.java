package com.gustavo.backend.modules.inventory.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record StockSedeRequestDto(
        @NotNull(message = "El producto es obligatorio")
        Integer productoId,
        @NotNull(message = "La sede es obligatoria")
        Integer sedeId,
        @NotNull(message = "La cantidad es obligatoria")
        @PositiveOrZero(message = "La cantidad no puede ser negativa")
        Integer cantidad
) {
}
