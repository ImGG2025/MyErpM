package com.gustavo.backend.modules.identity.roles.dto;

import java.time.LocalDateTime;
import java.util.Set;

public record RolResponseDto(
        Integer id,
        String nombre,
        String descripcion,
        String color,
        Boolean isSuperAdmin,
        Boolean esSistema,
        Set<Integer> permisosIds,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
