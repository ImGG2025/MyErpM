package com.gustavo.backend.modules.catalog.marca.dto;

import java.time.LocalDateTime;

public record MarcaResponseDto(
        Integer id,
        String nombre,
        String descripcion,
        String slug,
        String imagen,
        Boolean publicadoWeb,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
