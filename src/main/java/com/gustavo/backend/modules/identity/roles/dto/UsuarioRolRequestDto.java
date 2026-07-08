package com.gustavo.backend.modules.identity.roles.dto;

import jakarta.validation.constraints.NotNull;

public record UsuarioRolRequestDto(
        @NotNull(message = "El ID del rol es requerido")
        Integer rolId,
        Integer sedeId
) {
}
