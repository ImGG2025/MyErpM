package com.gustavo.backend.modules.organization.sede.dto;

import com.gustavo.backend.common.enums.TipoAlmacen;
import jakarta.validation.constraints.NotBlank;

public record SedeRequestDto(
        @NotBlank(message = "El nombre de la sede es requerido")
        String nombre,
        String direccion,
        String telefono,
        TipoAlmacen tipoAlmacen,
        Boolean esVendible,
        Boolean publicadoWeb
) {
}
