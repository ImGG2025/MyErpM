package com.gustavo.backend.modules.identity.roles.service;

import com.gustavo.backend.modules.identity.roles.dto.ModuloDto;
import com.gustavo.backend.modules.identity.roles.dto.PermisosEfectivosDto;
import com.gustavo.backend.modules.identity.roles.dto.RolRequestDto;
import com.gustavo.backend.modules.identity.roles.dto.RolResponseDto;
import com.gustavo.backend.modules.identity.roles.dto.UsuarioPermisoRequestDto;
import com.gustavo.backend.modules.identity.roles.dto.UsuarioPermisoResponseDto;

import com.gustavo.backend.modules.identity.roles.dto.UsuarioRolRequestDto;
import com.gustavo.backend.modules.identity.roles.dto.UsuarioRolResponseDto;

import java.util.List;

public interface RolService {
    List<RolResponseDto> listarRoles();

    RolResponseDto obtenerRol(Integer id);

    RolResponseDto crearRol(RolRequestDto rolRequestDto);

    RolResponseDto actualizarRol(Integer id, RolRequestDto rolRequestDto);

    void eliminarRol(Integer id);

    List<ModuloDto> obtenerMatrizModulosPermisos();

    UsuarioPermisoResponseDto guardarOverrideUsuario(Integer usuarioId, UsuarioPermisoRequestDto requestDto);

    PermisosEfectivosDto obtenerPermisosEfectivos(Integer usuarioId, Integer sedeId);

    UsuarioRolResponseDto asignarRolUsuario(Integer usuarioId, UsuarioRolRequestDto requestDto);

    void removerRolUsuario(Integer usuarioId, Integer rolId, Integer sedeId);

    List<UsuarioRolResponseDto> listarRolesUsuario(Integer usuarioId);
}
