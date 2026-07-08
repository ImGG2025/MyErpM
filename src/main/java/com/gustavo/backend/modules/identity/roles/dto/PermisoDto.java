package com.gustavo.backend.modules.identity.roles.dto;

public record PermisoDto(
        Integer id,
        String clave,
        String nombre,
        Integer moduloId,
        String descripcion
) {
}
