package com.gustavo.backend.modules.sales.dto;

import jakarta.validation.constraints.NotBlank;

public record ClienteRequestDto(
        @NotBlank(message = "El nombre del cliente es obligatorio")
        String nombre,
        String documento,
        String direccion,
        String telefono,
        String email
) {
}
