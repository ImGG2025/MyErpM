package com.gustavo.backend.modules.identity.usuario.mapper;

import com.gustavo.backend.modules.identity.usuario.dto.UsuarioRequestDto;
import com.gustavo.backend.modules.identity.usuario.dto.UsuarioResponseDto;
import com.gustavo.backend.modules.identity.usuario.model.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    UsuarioResponseDto toResponseDto(Usuario usuario);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "intentosFallidos", ignore = true)
    @Mapping(target = "ultimoAcceso", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Usuario toEntity(UsuarioRequestDto usuarioRequestDto);
}
