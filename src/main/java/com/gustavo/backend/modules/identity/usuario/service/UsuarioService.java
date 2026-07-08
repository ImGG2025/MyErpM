package com.gustavo.backend.modules.identity.usuario.service;

import com.gustavo.backend.modules.identity.usuario.dto.UsuarioRequestDto;
import com.gustavo.backend.modules.identity.usuario.dto.UsuarioResponseDto;
import com.gustavo.backend.modules.identity.usuario.dto.UsuarioUpdateRequestDto;

import java.util.List;

public interface UsuarioService {
    UsuarioResponseDto crearUsuario(UsuarioRequestDto usuarioRequestDto);

    UsuarioResponseDto obtenerPorId(Integer id);

    List<UsuarioResponseDto> listarTodos();

    UsuarioResponseDto actualizarUsuario(Integer id, UsuarioUpdateRequestDto usuarioUpdateRequestDto);

    UsuarioResponseDto actualizarEstado(Integer id, String estado);

    void eliminarUsuario(Integer id);
}
