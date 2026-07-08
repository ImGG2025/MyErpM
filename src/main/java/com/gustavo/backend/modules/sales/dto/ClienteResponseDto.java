package com.gustavo.backend.modules.sales.dto;

import java.time.LocalDateTime;

public record ClienteResponseDto(
        Integer id,
        String nombre,
        String documento,
        String direccion,
        String telefono,
        String email,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
