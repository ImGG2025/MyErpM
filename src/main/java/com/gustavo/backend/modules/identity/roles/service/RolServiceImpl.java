package com.gustavo.backend.modules.identity.roles.service;

import com.gustavo.backend.exceptions.ResourceNotFoundException;
import com.gustavo.backend.modules.identity.roles.dto.ModuloDto;
import com.gustavo.backend.modules.identity.roles.dto.PermisoDto;
import com.gustavo.backend.modules.identity.roles.dto.PermisosEfectivosDto;
import com.gustavo.backend.modules.identity.roles.dto.RolRequestDto;
import com.gustavo.backend.modules.identity.roles.dto.RolResponseDto;
import com.gustavo.backend.modules.identity.roles.dto.UsuarioPermisoRequestDto;
import com.gustavo.backend.modules.identity.roles.dto.UsuarioPermisoResponseDto;
import com.gustavo.backend.modules.identity.roles.dto.UsuarioRolRequestDto;
import com.gustavo.backend.modules.identity.roles.dto.UsuarioRolResponseDto;
import com.gustavo.backend.modules.identity.roles.model.Modulo;
import com.gustavo.backend.modules.identity.roles.model.Permiso;
import com.gustavo.backend.modules.identity.roles.model.Rol;
import com.gustavo.backend.modules.identity.roles.model.RolPermiso;
import com.gustavo.backend.modules.identity.roles.model.TipoOverride;
import com.gustavo.backend.modules.identity.roles.model.UsuarioPermiso;
import com.gustavo.backend.modules.identity.roles.model.UsuarioRol;
import com.gustavo.backend.modules.identity.roles.repository.ModuloRepository;
import com.gustavo.backend.modules.identity.roles.repository.PermisoRepository;
import com.gustavo.backend.modules.identity.roles.repository.RolRepository;
import com.gustavo.backend.modules.identity.roles.repository.UsuarioPermisoRepository;
import com.gustavo.backend.modules.identity.roles.repository.UsuarioRolRepository;
import com.gustavo.backend.modules.identity.usuario.model.Usuario;
import com.gustavo.backend.modules.identity.usuario.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class RolServiceImpl implements RolService {
    private final RolRepository rolRepository;
    private final PermisoRepository permisoRepository;
    private final ModuloRepository moduloRepository;
    private final UsuarioRepository usuarioRepository;
    private final UsuarioRolRepository usuarioRolRepository;
    private final UsuarioPermisoRepository usuarioPermisoRepository;

    public RolServiceImpl(RolRepository rolRepository, PermisoRepository permisoRepository,
                          ModuloRepository moduloRepository, UsuarioRepository usuarioRepository,
                          UsuarioRolRepository usuarioRolRepository,
                          UsuarioPermisoRepository usuarioPermisoRepository) {
        this.rolRepository = rolRepository;
        this.permisoRepository = permisoRepository;
        this.moduloRepository = moduloRepository;
        this.usuarioRepository = usuarioRepository;
        this.usuarioRolRepository = usuarioRolRepository;
        this.usuarioPermisoRepository = usuarioPermisoRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<RolResponseDto> listarRoles() {
        return rolRepository.findByDeletedAtIsNull()
                .stream()
                .map(this::toRolResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public RolResponseDto obtenerRol(Integer id) {
        return toRolResponseDto(buscarRol(id));
    }

    @Override
    @Transactional
    public RolResponseDto crearRol(RolRequestDto rolRequestDto) {
        rolRepository.findByNombre(rolRequestDto.nombre())
                .ifPresent(rol -> {
                    throw new IllegalArgumentException("Ya existe un rol con nombre: " + rolRequestDto.nombre());
                });

        Rol rol = new Rol();
        aplicarDatosRol(rol, rolRequestDto);
        sincronizarPermisos(rol, rolRequestDto.permisosIds());
        return toRolResponseDto(rolRepository.save(rol));
    }

    @Override
    @Transactional
    public RolResponseDto actualizarRol(Integer id, RolRequestDto rolRequestDto) {
        Rol rol = buscarRol(id);
        rolRepository.findByNombre(rolRequestDto.nombre())
                .filter(existente -> !existente.getId().equals(id))
                .ifPresent(existente -> {
                    throw new IllegalArgumentException("Ya existe un rol con nombre: " + rolRequestDto.nombre());
                });

        aplicarDatosRol(rol, rolRequestDto);
        sincronizarPermisos(rol, rolRequestDto.permisosIds());
        return toRolResponseDto(rolRepository.save(rol));
    }

    @Override
    @Transactional
    public void eliminarRol(Integer id) {
        Rol rol = buscarRol(id);
        if (Boolean.TRUE.equals(rol.getEsSistema())) {
            throw new IllegalArgumentException("No se puede eliminar un rol de sistema");
        }
        rol.setDeletedAt(LocalDateTime.now());
        rolRepository.save(rol);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ModuloDto> obtenerMatrizModulosPermisos() {
        return moduloRepository.findAllByOrderByOrdenAsc()
                .stream()
                .map(this::toModuloDto)
                .toList();
    }

    @Override
    @Transactional
    public UsuarioPermisoResponseDto guardarOverrideUsuario(Integer usuarioId, UsuarioPermisoRequestDto requestDto) {
        Usuario usuario = buscarUsuario(usuarioId);
        Permiso permiso = buscarPermiso(requestDto.permisoId());

        UsuarioPermiso usuarioPermiso = usuarioPermisoRepository
                .findByUsuarioIdAndPermisoIdAndSedeId(usuarioId, requestDto.permisoId(), requestDto.sedeId())
                .orElseGet(UsuarioPermiso::new);

        usuarioPermiso.setUsuario(usuario);
        usuarioPermiso.setPermiso(permiso);
        usuarioPermiso.setTipo(requestDto.tipo());
        usuarioPermiso.setSedeId(requestDto.sedeId());
        usuarioPermiso.setMotivo(requestDto.motivo());
        usuarioPermiso.setCreadoPor(requestDto.creadoPor());
        usuarioPermiso.setExpiraEn(requestDto.expiraEn());

        return toUsuarioPermisoResponseDto(usuarioPermisoRepository.save(usuarioPermiso));
    }

    @Override
    @Transactional(readOnly = true)
    public PermisosEfectivosDto obtenerPermisosEfectivos(Integer usuarioId, Integer sedeId) {
        buscarUsuario(usuarioId);

        Set<String> permisos = new HashSet<>();
        List<UsuarioRol> usuarioRoles = usuarioRolRepository.findVigentesParaUsuarioYSede(usuarioId, sedeId);
        boolean superAdmin = usuarioRoles.stream()
                .map(ur -> ur.getRol())
                .anyMatch(rol -> Boolean.TRUE.equals(rol.getIsSuperAdmin()));

        if (superAdmin) {
            permisoRepository.findByDeletedAtIsNull()
                    .stream()
                    .map(p -> p.getClave())
                    .forEach(permisos::add);
        } else {
            usuarioRoles.stream()
                    .map(ur -> ur.getRol())
                    .flatMap(rol -> rol.getPermisos().stream())
                    .map(rp -> rp.getPermiso())
                    .filter(permiso -> permiso.getDeletedAt() == null)
                    .map(p -> p.getClave())
                    .forEach(permisos::add);
        }

        usuarioPermisoRepository.findOverridesVigentes(usuarioId, sedeId, LocalDateTime.now())
                .forEach(override -> aplicarOverride(permisos, override));

        return new PermisosEfectivosDto(usuarioId, sedeId, permisos);
    }

    private void aplicarDatosRol(Rol rol, RolRequestDto rolRequestDto) {
        rol.setNombre(rolRequestDto.nombre());
        rol.setDescripcion(rolRequestDto.descripcion());
        rol.setColor(rolRequestDto.color() == null || rolRequestDto.color().isBlank()
                ? "#3b82f6"
                : rolRequestDto.color());
        rol.setIsSuperAdmin(Boolean.TRUE.equals(rolRequestDto.isSuperAdmin()));
    }

    private void sincronizarPermisos(Rol rol, Set<Integer> permisosIds) {
        rol.getPermisos().clear();
        if (permisosIds == null || permisosIds.isEmpty()) {
            return;
        }

        List<Permiso> permisos = permisoRepository.findAllById(permisosIds);
        if (permisos.size() != permisosIds.size()) {
            throw new IllegalArgumentException("Uno o mas permisos no existen");
        }
        permisos.forEach(permiso -> rol.getPermisos().add(new RolPermiso(rol, permiso)));
    }

    private void aplicarOverride(Set<String> permisos, UsuarioPermiso override) {
        String clave = override.getPermiso().getClave();
        if (override.getTipo() == TipoOverride.DENY) {
            permisos.remove(clave);
            return;
        }
        permisos.add(clave);
    }

    private Rol buscarRol(Integer id) {
        return rolRepository.findById(id)
                .filter(rol -> rol.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Rol con id " + id + " no se encuentra"));
    }

    private Permiso buscarPermiso(Integer id) {
        return permisoRepository.findById(id)
                .filter(permiso -> permiso.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Permiso con id " + id + " no se encuentra"));
    }

    private Usuario buscarUsuario(Integer id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario con id " + id + " no se encuentra"));
    }

    private RolResponseDto toRolResponseDto(Rol rol) {
        Set<Integer> permisosIds = rol.getPermisos()
                .stream()
                .map(rp -> rp.getPermiso())
                .filter(Objects::nonNull)
                .map(p -> p.getId())
                .collect(Collectors.toSet());

        return new RolResponseDto(
                rol.getId(),
                rol.getNombre(),
                rol.getDescripcion(),
                rol.getColor(),
                rol.getIsSuperAdmin(),
                rol.getEsSistema(),
                permisosIds,
                rol.getCreatedAt(),
                rol.getUpdatedAt()
        );
    }

    private ModuloDto toModuloDto(Modulo modulo) {
        List<PermisoDto> permisos = modulo.getPermisos()
                .stream()
                .filter(permiso -> permiso.getDeletedAt() == null)
                .map(this::toPermisoDto)
                .toList();

        return new ModuloDto(
                modulo.getId(),
                modulo.getClave(),
                modulo.getNombre(),
                modulo.getIcono(),
                modulo.getDescripcion(),
                modulo.getOrden(),
                modulo.getActivo(),
                permisos
        );
    }

    private PermisoDto toPermisoDto(Permiso permiso) {
        return new PermisoDto(
                permiso.getId(),
                permiso.getClave(),
                permiso.getNombre(),
                permiso.getModulo().getId(),
                permiso.getDescripcion()
        );
    }

    private UsuarioPermisoResponseDto toUsuarioPermisoResponseDto(UsuarioPermiso usuarioPermiso) {
        return new UsuarioPermisoResponseDto(
                usuarioPermiso.getId(),
                usuarioPermiso.getUsuario().getId(),
                usuarioPermiso.getPermiso().getId(),
                usuarioPermiso.getPermiso().getClave(),
                usuarioPermiso.getTipo(),
                usuarioPermiso.getSedeId(),
                usuarioPermiso.getMotivo(),
                usuarioPermiso.getCreadoPor(),
                usuarioPermiso.getExpiraEn(),
                usuarioPermiso.getCreatedAt()
        );
    }

    @Override
    @Transactional
    public UsuarioRolResponseDto asignarRolUsuario(Integer usuarioId, UsuarioRolRequestDto requestDto) {
        Usuario usuario = buscarUsuario(usuarioId);
        Rol rol = buscarRol(requestDto.rolId());

        UsuarioRol usuarioRol = usuarioRolRepository.findByUsuarioIdAndRolIdAndSedeId(usuarioId, requestDto.rolId(), requestDto.sedeId())
                .orElseGet(() -> {
                    UsuarioRol ur = new UsuarioRol();
                    ur.setUsuario(usuario);
                    ur.setRol(rol);
                    ur.setSedeId(requestDto.sedeId());
                    return ur;
                });

        return toUsuarioRolResponseDto(usuarioRolRepository.save(usuarioRol));
    }

    @Override
    @Transactional
    public void removerRolUsuario(Integer usuarioId, Integer rolId, Integer sedeId) {
        UsuarioRol usuarioRol = usuarioRolRepository.findByUsuarioIdAndRolIdAndSedeId(usuarioId, rolId, sedeId)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró la asignación de rol para el usuario"));
        usuarioRolRepository.delete(usuarioRol);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioRolResponseDto> listarRolesUsuario(Integer usuarioId) {
        buscarUsuario(usuarioId);
        return usuarioRolRepository.findByUsuarioId(usuarioId)
                .stream()
                .map(this::toUsuarioRolResponseDto)
                .toList();
    }

    private UsuarioRolResponseDto toUsuarioRolResponseDto(UsuarioRol usuarioRol) {
        return new UsuarioRolResponseDto(
                usuarioRol.getId(),
                usuarioRol.getUsuario().getId(),
                usuarioRol.getUsuario().getUsername(),
                usuarioRol.getRol().getId(),
                usuarioRol.getRol().getNombre(),
                usuarioRol.getSedeId(),
                usuarioRol.getCreatedAt()
        );
    }
}
