package com.gustavo.backend.modules.inventory.dto;

import com.gustavo.backend.common.enums.CondicionSerie;
import com.gustavo.backend.common.enums.EstadoUnidadProducto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record UnidadProductoRequestDto(
        @NotNull(message = "El producto es obligatorio")
        Integer productoId,
        @NotNull(message = "La sede es obligatoria")
        Integer sedeId,
        @NotBlank(message = "El numero de serie es obligatorio")
        String numeroSerie,
        EstadoUnidadProducto estado,
        CondicionSerie condicion,
        String ubicacionActual,
        Integer ventaDetalleId,
        Integer prestamoId,
        Integer ordenCompraDetalleId,
        Integer loteId,
        Integer varianteId,
        LocalDateTime fechaGarantiaInicio,
        LocalDateTime fechaGarantiaFin,
        String historialGarantia
) {
}
