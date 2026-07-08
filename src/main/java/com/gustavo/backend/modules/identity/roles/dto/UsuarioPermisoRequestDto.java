package com.gustavo.backend.modules.identity.roles.dto;

import com.gustavo.backend.modules.identity.roles.model.TipoOverride;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record UsuarioPermisoRequestDto(
        @NotNull(message = "El permiso es requerido")
        Integer permisoId,
        @NotNull(message = "El tipo de override es requerido")
        TipoOverride tipo,
        Integer sedeId,
        String motivo,
        Integer creadoPor,
        LocalDateTime expiraEn
) {
}
