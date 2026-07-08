package com.gustavo.backend.modules.identity.roles.service;

import com.gustavo.backend.modules.identity.roles.dto.ModuloDto;
import com.gustavo.backend.modules.identity.roles.dto.ModuloRequestDto;
import com.gustavo.backend.modules.identity.roles.dto.PermisoDto;
import com.gustavo.backend.modules.identity.roles.dto.PermisoRequestDto;

import java.util.List;

public interface ModuloPermisoService {
    List<ModuloDto> listarModulos();

    ModuloDto obtenerModulo(Integer id);

    ModuloDto crearModulo(ModuloRequestDto requestDto);

    ModuloDto actualizarModulo(Integer id, ModuloRequestDto requestDto);

    List<PermisoDto> listarPermisos();

    PermisoDto obtenerPermiso(Integer id);

    PermisoDto crearPermiso(PermisoRequestDto requestDto);

    PermisoDto actualizarPermiso(Integer id, PermisoRequestDto requestDto);

    void eliminarPermiso(Integer id);
}
