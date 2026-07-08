package com.gustavo.backend.modules.identity.roles.dto;

import java.time.LocalDateTime;

public record UsuarioRolResponseDto(
        Integer id,
        Integer usuarioId,
        String username,
        Integer rolId,
        String rolNombre,
        Integer sedeId,
        LocalDateTime createdAt
) {
}
