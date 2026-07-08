package com.gustavo.backend.modules.sales.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.List;

public record VentaRequestDto(
        @NotBlank(message = "El tipo de documento es obligatorio")
        String tipoDocumento,
        String numeroGuia,
        Integer clienteId,
        String clienteNombre,
        String clienteDocumento,
        @NotNull(message = "La sede es obligatoria")
        Integer sedeId,
        @NotNull(message = "El usuario es obligatorio")
        Integer usuarioId,
        Integer vendedorId,
        String metodoPago,
        @NotNull(message = "El monto pagado es obligatorio")
        @PositiveOrZero(message = "El monto pagado no puede ser negativo")
        Long montoPagado,
        String serie,
        Integer correlativo,
        Long gravada,
        Long igv,
        Integer destinoVentaId,
        String comentarios,
        @NotEmpty(message = "La venta debe tener al menos un detalle")
        List<@Valid VentaDetalleRequestDto> detalles
) {
}
