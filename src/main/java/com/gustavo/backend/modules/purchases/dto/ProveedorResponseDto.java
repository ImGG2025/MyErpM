package com.gustavo.backend.modules.purchases.dto;

import java.time.LocalDateTime;

public record ProveedorResponseDto(
        Integer id,
        String nombre,
        String tipo,
        String documento,
        String telefono,
        String email,
        String direccion,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
