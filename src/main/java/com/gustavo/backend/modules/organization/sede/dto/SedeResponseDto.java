package com.gustavo.backend.modules.organization.sede.dto;

import com.gustavo.backend.common.enums.EstadoGeneral;
import com.gustavo.backend.common.enums.TipoAlmacen;

import java.time.LocalDateTime;

public record SedeResponseDto(
        Integer id,
        String nombre,
        String direccion,
        String telefono,
        EstadoGeneral estado,
        TipoAlmacen tipoAlmacen,
        Boolean esVendible,
        Boolean publicadoWeb,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
