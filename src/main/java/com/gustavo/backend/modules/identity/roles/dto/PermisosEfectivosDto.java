package com.gustavo.backend.modules.identity.roles.dto;

import java.util.Set;

public record PermisosEfectivosDto(
        Integer usuarioId,
        Integer sedeId,
        Set<String> permisos
) {
}
