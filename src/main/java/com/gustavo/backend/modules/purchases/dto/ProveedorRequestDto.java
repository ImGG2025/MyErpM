package com.gustavo.backend.modules.purchases.dto;

import jakarta.validation.constraints.NotBlank;

public record ProveedorRequestDto(
        @NotBlank(message = "El nombre del proveedor es obligatorio")
        String nombre,
        String tipo,
        String documento,
        String telefono,
        String email,
        String direccion
) {
}
