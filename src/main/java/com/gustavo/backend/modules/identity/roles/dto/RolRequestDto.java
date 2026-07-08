package com.gustavo.backend.modules.identity.roles.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.Set;

public record RolRequestDto(
        @NotBlank(message = "El nombre del rol es requerido")
        String nombre,
        String descripcion,
        String color,
        Boolean isSuperAdmin,
        Set<Integer> permisosIds
) {
}
