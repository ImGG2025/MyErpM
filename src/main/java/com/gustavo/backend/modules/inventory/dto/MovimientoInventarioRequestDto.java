package com.gustavo.backend.modules.inventory.dto;

import com.gustavo.backend.common.enums.EstadoMovimientoInventario;
import com.gustavo.backend.common.enums.TipoMovimientoInventario;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record MovimientoInventarioRequestDto(
        @NotNull(message = "El producto es obligatorio")
        Integer productoId,
        @NotNull(message = "La sede es obligatoria")
        Integer sedeId,
        Integer sedeDestinoId,
        @NotNull(message = "La cantidad es obligatoria")
        @Positive(message = "La cantidad debe ser mayor a cero")
        Integer cantidad,
        @NotNull(message = "El tipo de movimiento es obligatorio")
        TipoMovimientoInventario tipo,
        String motivo,
        String referenciaId,
        EstadoMovimientoInventario estado,
        @NotNull(message = "El usuario es obligatorio")
        Integer usuarioId
) {
}
