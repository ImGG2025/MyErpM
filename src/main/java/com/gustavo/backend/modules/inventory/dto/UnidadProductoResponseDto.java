package com.gustavo.backend.modules.inventory.dto;

import com.gustavo.backend.common.enums.CondicionSerie;
import com.gustavo.backend.common.enums.EstadoUnidadProducto;

import java.time.LocalDateTime;

public record UnidadProductoResponseDto(
        Integer id,
        Integer productoId,
        String productoNombre,
        Integer sedeId,
        String sedeNombre,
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
        String historialGarantia,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
