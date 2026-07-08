package com.gustavo.backend.modules.catalog.marca.dto;

import jakarta.validation.constraints.NotBlank;

public record MarcaRequestDto(
        @NotBlank(message = "El nombre de la marca es obligatorio")
        String nombre,
        String descripcion,
        String slug,
        String imagen,
        Boolean publicadoWeb
) {
}
