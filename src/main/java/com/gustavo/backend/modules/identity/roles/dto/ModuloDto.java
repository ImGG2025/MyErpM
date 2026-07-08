package com.gustavo.backend.modules.identity.roles.dto;

import java.util.List;

public record ModuloDto(
        Integer id,
        String clave,
        String nombre,
        String icono,
        String descripcion,
        Integer orden,
        Boolean activo,
        List<PermisoDto> permisos
) {
}
