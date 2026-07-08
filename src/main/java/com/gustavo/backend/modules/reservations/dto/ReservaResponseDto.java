package com.gustavo.backend.modules.reservations.dto;

import java.time.LocalDateTime;
import java.util.List;

public record ReservaResponseDto(
        Integer id,
        String codigo,
        Integer clienteId,
        String clienteNombre,
        String clienteDocumento,
        String clienteTelefono,
        Integer sedeId,
        String sedeNombre,
        String estado,
        LocalDateTime fechaExpiracion,
        Long total,
        String totalDecimal,
        Boolean esManual,
        Integer usuarioId,
        String usuarioUsername,
        List<ReservaDetalleResponseDto> detalles,
        LocalDateTime createdAt
) {
}
