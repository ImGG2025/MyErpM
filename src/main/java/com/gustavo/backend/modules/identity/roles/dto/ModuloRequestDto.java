package com.gustavo.backend.modules.identity.roles.dto;

import jakarta.validation.constraints.NotBlank;

public record ModuloRequestDto(
        @NotBlank(message = "La clave del modulo es requerida")
        String clave,
        @NotBlank(message = "El nombre del modulo es requerido")
        String nombre,
        String icono,
        String descripcion,
        Integer orden,
        Boolean activo,
        Boolean esSistema
) {
}
