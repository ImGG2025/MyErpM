package com.gustavo.backend.modules.identity.roles.dto;

import com.gustavo.backend.modules.identity.roles.model.TipoOverride;

import java.time.LocalDateTime;

public record UsuarioPermisoResponseDto(
        Integer id,
        Integer usuarioId,
        Integer permisoId,
        String permisoClave,
        TipoOverride tipo,
        Integer sedeId,
        String motivo,
        Integer creadoPor,
        LocalDateTime expiraEn,
        LocalDateTime createdAt
) {
}
