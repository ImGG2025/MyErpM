package com.gustavo.backend.modules.reservations.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record ReservaDetalleRequestDto(
        Integer productoId,
        String nombreManual,
        @NotNull(message = "La cantidad es obligatoria")
        @Min(value = 1, message = "La cantidad debe ser mayor a cero")
        Integer cantidad,
        @NotNull(message = "El precio unitario es obligatorio")
        @Min(value = 0, message = "El precio unitario no puede ser negativo")
        Long precioUnitario,
        List<String> series
) {
}
