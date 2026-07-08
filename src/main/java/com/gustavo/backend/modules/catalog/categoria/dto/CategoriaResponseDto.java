package com.gustavo.backend.modules.catalog.categoria.dto;

import java.time.LocalDateTime;

public record CategoriaResponseDto(
        Integer id,
        String nombre,
        String descripcion,
        String slug,
        String imagen,
        String icono,
        String bannerTitulo,
        String bannerDesc,
        Boolean publicadoWeb,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
