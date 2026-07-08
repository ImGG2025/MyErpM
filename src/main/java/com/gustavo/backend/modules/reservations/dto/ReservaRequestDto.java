package com.gustavo.backend.modules.reservations.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.List;

public record ReservaRequestDto(
        Integer clienteId,
        String clienteNombre,
        String clienteDocumento,
        String clienteTelefono,
        @NotNull(message = "La sede es obligatoria")
        Integer sedeId,
        @NotNull(message = "El usuario es obligatorio")
        Integer usuarioId,
        @NotNull(message = "La fecha de expiracion es obligatoria")
        LocalDateTime fechaExpiracion,
        Boolean esManual,
        @NotEmpty(message = "La reserva debe tener al menos un detalle")
        List<@Valid ReservaDetalleRequestDto> detalles
) {
}
