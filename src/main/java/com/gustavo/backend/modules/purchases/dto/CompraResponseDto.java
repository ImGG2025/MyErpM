package com.gustavo.backend.modules.purchases.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record CompraResponseDto(
        Integer id,
        String numeroGuia,
        String tipoDocumento,
        String numeroDocumento,
        String operacion,
        Integer proveedorId,
        String proveedorNombre,
        Integer sedeId,
        String sedeNombre,
        Integer usuarioId,
        String usuarioUsername,
        LocalDate fechaEmision,
        LocalDateTime fechaRecepcion,
        String estado,
        String observaciones,
        Long totalCosto,
        String totalCostoDecimal,
        List<CompraDetalleResponseDto> detalles,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
