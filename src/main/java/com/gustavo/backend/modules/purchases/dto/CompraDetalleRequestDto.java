package com.gustavo.backend.modules.purchases.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.List;

public record CompraDetalleRequestDto(
        @NotNull(message = "El producto es obligatorio")
        Integer productoId,
        @NotNull(message = "La cantidad pedida es obligatoria")
        @Positive(message = "La cantidad pedida debe ser mayor a cero")
        Integer cantidadPedida,
        @NotNull(message = "La cantidad recibida es obligatoria")
        @PositiveOrZero(message = "La cantidad recibida no puede ser negativa")
        Integer cantidadRecibida,
        @NotNull(message = "El costo unitario es obligatorio")
        @PositiveOrZero(message = "El costo unitario no puede ser negativo")
        Long costoUnitario,
        Boolean tieneGarantia,
        String documentoGarantia,
        Integer garantiaDias,
        List<String> seriesList
) {
}
