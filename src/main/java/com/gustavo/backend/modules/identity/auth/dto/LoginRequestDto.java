package com.gustavo.backend.modules.identity.auth.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequestDto(
        @NotBlank(message = "El nombre de usuario es requerido")
        String username,
        @NotBlank(message = "La contraseña es requerida")
        String password
) {
}
