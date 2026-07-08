package com.gustavo.backend.modules.catalog.categoria.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoriaRequestDto(
        @NotBlank(message = "El nombre de la categoria es obligatorio")
        String nombre,
        String descripcion,
        String slug,
        String imagen,
        String icono,
        String bannerTitulo,
        String bannerDesc,
        Boolean publicadoWeb
) {
}
