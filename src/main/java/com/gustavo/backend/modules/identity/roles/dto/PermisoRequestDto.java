package com.gustavo.backend.modules.identity.roles.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PermisoRequestDto(
        @NotBlank(message = "La clave del permiso es requerida")
        String clave,
        @NotBlank(message = "El nombre del permiso es requerido")
        String nombre,
        @NotNull(message = "El modulo es requerido")
        Integer moduloId,
        String descripcion,
        Boolean esSistema
) {
}
