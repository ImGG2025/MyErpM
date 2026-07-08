package com.gustavo.backend.modules.inventory.dto;

import com.gustavo.backend.common.enums.EstadoMovimientoInventario;
import com.gustavo.backend.common.enums.TipoMovimientoInventario;

import java.time.LocalDateTime;

public record MovimientoInventarioResponseDto(
        Integer id,
        Integer productoId,
        String productoNombre,
        Integer sedeId,
        String sedeNombre,
        Integer sedeDestinoId,
        String sedeDestinoNombre,
        Integer cantidad,
        TipoMovimientoInventario tipo,
        String motivo,
        String referenciaId,
        EstadoMovimientoInventario estado,
        Integer usuarioId,
        String usuarioUsername,
        LocalDateTime createdAt
) {
}
