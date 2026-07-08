package com.gustavo.backend.modules.identity.usuario.service;

import com.gustavo.backend.common.enums.EstadoGeneral;
import com.gustavo.backend.exceptions.ResourceNotFoundException;
import com.gustavo.backend.modules.identity.usuario.dto.UsuarioRequestDto;
import com.gustavo.backend.modules.identity.usuario.dto.UsuarioResponseDto;
import com.gustavo.backend.modules.identity.usuario.dto.UsuarioUpdateRequestDto;
import com.gustavo.backend.modules.identity.usuario.mapper.UsuarioMapper;
import com.gustavo.backend.modules.identity.roles.repository.UsuarioPermisoRepository;
import com.gustavo.backend.modules.identity.roles.repository.UsuarioRolRepository;
import com.gustavo.backend.modules.identity.usuario.model.Usuario;
import com.gustavo.backend.modules.identity.usuario.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioMapper usuarioMapper;
    private final UsuarioRolRepository usuarioRolRepository;
    private final UsuarioPermisoRepository usuarioPermisoRepository;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder,
                              UsuarioMapper usuarioMapper, UsuarioRolRepository usuarioRolRepository,
                              UsuarioPermisoRepository usuarioPermisoRepository) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.usuarioMapper = usuarioMapper;
        this.usuarioRolRepository = usuarioRolRepository;
        this.usuarioPermisoRepository = usuarioPermisoRepository;
    }

    @Override
    @Transactional
    public UsuarioResponseDto crearUsuario(UsuarioRequestDto usuarioRequestDto) {
        validarUsuarioUnico(usuarioRequestDto);

        Usuario usuario = usuarioMapper.toEntity(usuarioRequestDto);
        usuario.setPasswordHash(passwordEncoder.encode(usuarioRequestDto.getPassword()));
        usuario.setEstado(EstadoGeneral.ACTIVO);
        usuario.setRequiereCambioPass(Boolean.TRUE.equals(usuarioRequestDto.getRequiereCambioPass()));

        return usuarioMapper.toResponseDto(usuarioRepository.save(usuario));
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioResponseDto obtenerPorId(Integer id) {
        return usuarioMapper.toResponseDto(buscarUsuarioPorId(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioResponseDto> listarTodos() {
        return usuarioRepository.findAll()
                .stream()
                .map(usuarioMapper::toResponseDto)
                .toList();
    }

    @Override
    @Transactional
    public UsuarioResponseDto actualizarUsuario(Integer id, UsuarioUpdateRequestDto usuarioUpdateRequestDto) {
        Usuario usuario = buscarUsuarioPorId(id);
        validarUsuarioUnicoParaActualizacion(usuario, usuarioUpdateRequestDto);

        usuario.setUsername(usuarioUpdateRequestDto.getUsername());
        usuario.setEmail(usuarioUpdateRequestDto.getEmail());
        usuario.setEmpleadoId(usuarioUpdateRequestDto.getEmpleadoId());
        usuario.setRequiereCambioPass(Boolean.TRUE.equals(usuarioUpdateRequestDto.getRequiereCambioPass()));
        actualizarPasswordSiCorresponde(usuario, usuarioUpdateRequestDto.getPassword());

        return usuarioMapper.toResponseDto(usuarioRepository.save(usuario));
    }

    @Override
    @Transactional
    public UsuarioResponseDto actualizarEstado(Integer id, String estado) {
        Usuario usuario = buscarUsuarioPorId(id);
        usuario.setEstado(parsearEstado(estado));
        return usuarioMapper.toResponseDto(usuarioRepository.save(usuario));
    }

    @Override
    @Transactional
    public void eliminarUsuario(Integer id) {
        if (!usuarioRepository.existsById(id)) {
            throw new ResourceNotFoundException("Usuario con id " + id + " no se encuentra");
        }
        usuarioRolRepository.deleteByUsuarioId(id);
        usuarioPermisoRepository.deleteByUsuarioId(id);
        usuarioRepository.deleteById(id);
    }

    private Usuario buscarUsuarioPorId(Integer id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario con id " + id + " no se encuentra"));
    }

    private void validarUsuarioUnico(UsuarioRequestDto usuarioRequestDto) {
        if (usuarioRepository.existsByUsername(usuarioRequestDto.getUsername())) {
            throw new IllegalArgumentException("El nombre de usuario ya esta en uso");
        }
        if (usuarioRepository.existsByEmail(usuarioRequestDto.getEmail())) {
            throw new IllegalArgumentException("El correo electronico ya esta registrado");
        }
    }

    private void validarUsuarioUnicoParaActualizacion(Usuario usuario, UsuarioUpdateRequestDto usuarioUpdateRequestDto) {
        usuarioRepository.findByUsername(usuarioUpdateRequestDto.getUsername())
                .filter(usuarioExistente -> !usuarioExistente.getId().equals(usuario.getId()))
                .ifPresent(usuarioExistente -> {
                    throw new IllegalArgumentException("El nombre de usuario ya esta en uso");
                });

        usuarioRepository.findByEmail(usuarioUpdateRequestDto.getEmail())
                .filter(usuarioExistente -> !usuarioExistente.getId().equals(usuario.getId()))
                .ifPresent(usuarioExistente -> {
                    throw new IllegalArgumentException("El correo electronico ya esta registrado");
                });
    }

    private void actualizarPasswordSiCorresponde(Usuario usuario, String password) {
        if (!StringUtils.hasText(password)) {
            return;
        }
        if (password.length() < 6) {
            throw new IllegalArgumentException("La contrasena debe tener al menos 6 caracteres");
        }
        usuario.setPasswordHash(passwordEncoder.encode(password));
    }

    private EstadoGeneral parsearEstado(String estado) {
        try {
            return EstadoGeneral.valueOf(estado.toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Estado de usuario invalido: " + estado);
        }
    }

}
