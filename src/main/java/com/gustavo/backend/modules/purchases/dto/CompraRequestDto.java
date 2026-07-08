package com.gustavo.backend.modules.purchases.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record CompraRequestDto(
        String numeroGuia,
        String tipoDocumento,
        String numeroDocumento,
        String operacion,
        @NotNull(message = "El proveedor es obligatorio")
        Integer proveedorId,
        @NotNull(message = "La sede es obligatoria")
        Integer sedeId,
        @NotNull(message = "El usuario es obligatorio")
        Integer usuarioId,
        @NotNull(message = "La fecha de emision es obligatoria")
        LocalDate fechaEmision,
        LocalDateTime fechaRecepcion,
        String estado,
        String observaciones,
        @NotNull(message = "El total de costo es obligatorio")
        @PositiveOrZero(message = "El total de costo no puede ser negativo")
        Long totalCosto,
        @NotEmpty(message = "La compra debe tener al menos un detalle")
        List<@Valid CompraDetalleRequestDto> detalles
) {
}
