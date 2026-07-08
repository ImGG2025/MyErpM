package com.gustavo.backend.modules.identity.roles.service;

import com.gustavo.backend.exceptions.ResourceNotFoundException;
import com.gustavo.backend.modules.identity.roles.dto.ModuloDto;
import com.gustavo.backend.modules.identity.roles.dto.ModuloRequestDto;
import com.gustavo.backend.modules.identity.roles.dto.PermisoDto;
import com.gustavo.backend.modules.identity.roles.dto.PermisoRequestDto;
import com.gustavo.backend.modules.identity.roles.model.Modulo;
import com.gustavo.backend.modules.identity.roles.model.Permiso;
import com.gustavo.backend.modules.identity.roles.repository.ModuloRepository;
import com.gustavo.backend.modules.identity.roles.repository.PermisoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ModuloPermisoServiceImpl implements ModuloPermisoService {
    private final ModuloRepository moduloRepository;
    private final PermisoRepository permisoRepository;

    public ModuloPermisoServiceImpl(ModuloRepository moduloRepository, PermisoRepository permisoRepository) {
        this.moduloRepository = moduloRepository;
        this.permisoRepository = permisoRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ModuloDto> listarModulos() {
        return moduloRepository.findAllByOrderByOrdenAsc()
                .stream()
                .map(this::toModuloDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ModuloDto obtenerModulo(Integer id) {
        return toModuloDto(buscarModulo(id));
    }

    @Override
    @Transactional
    public ModuloDto crearModulo(ModuloRequestDto requestDto) {
        moduloRepository.findByClave(requestDto.clave())
                .ifPresent(modulo -> {
                    throw new IllegalArgumentException("Ya existe un modulo con clave: " + requestDto.clave());
                });

        Modulo modulo = new Modulo();
        aplicarDatosModulo(modulo, requestDto);
        return toModuloDto(moduloRepository.save(modulo));
    }

    @Override
    @Transactional
    public ModuloDto actualizarModulo(Integer id, ModuloRequestDto requestDto) {
        Modulo modulo = buscarModulo(id);
        moduloRepository.findByClave(requestDto.clave())
                .filter(existente -> !existente.getId().equals(id))
                .ifPresent(existente -> {
                    throw new IllegalArgumentException("Ya existe un modulo con clave: " + requestDto.clave());
                });

        aplicarDatosModulo(modulo, requestDto);
        return toModuloDto(moduloRepository.save(modulo));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PermisoDto> listarPermisos() {
        return permisoRepository.findByDeletedAtIsNull()
                .stream()
                .map(this::toPermisoDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public PermisoDto obtenerPermiso(Integer id) {
        return toPermisoDto(buscarPermiso(id));
    }

    @Override
    @Transactional
    public PermisoDto crearPermiso(PermisoRequestDto requestDto) {
        permisoRepository.findByClave(requestDto.clave())
                .ifPresent(permiso -> {
                    throw new IllegalArgumentException("Ya existe un permiso con clave: " + requestDto.clave());
                });

        Permiso permiso = new Permiso();
        aplicarDatosPermiso(permiso, requestDto);
        return toPermisoDto(permisoRepository.save(permiso));
    }

    @Override
    @Transactional
    public PermisoDto actualizarPermiso(Integer id, PermisoRequestDto requestDto) {
        Permiso permiso = buscarPermiso(id);
        permisoRepository.findByClave(requestDto.clave())
                .filter(existente -> !existente.getId().equals(id))
                .ifPresent(existente -> {
                    throw new IllegalArgumentException("Ya existe un permiso con clave: " + requestDto.clave());
                });

        aplicarDatosPermiso(permiso, requestDto);
        return toPermisoDto(permisoRepository.save(permiso));
    }

    @Override
    @Transactional
    public void eliminarPermiso(Integer id) {
        Permiso permiso = buscarPermiso(id);
        if (Boolean.TRUE.equals(permiso.getEsSistema())) {
            throw new IllegalArgumentException("No se puede eliminar un permiso de sistema");
        }
        permiso.setDeletedAt(LocalDateTime.now());
        permisoRepository.save(permiso);
    }

    private void aplicarDatosModulo(Modulo modulo, ModuloRequestDto requestDto) {
        modulo.setClave(requestDto.clave());
        modulo.setNombre(requestDto.nombre());
        modulo.setIcono(requestDto.icono());
        modulo.setDescripcion(requestDto.descripcion());
        modulo.setOrden(requestDto.orden() == null ? 0 : requestDto.orden());
        modulo.setActivo(requestDto.activo() == null || requestDto.activo());
        modulo.setEsSistema(Boolean.TRUE.equals(requestDto.esSistema()));
    }

    private void aplicarDatosPermiso(Permiso permiso, PermisoRequestDto requestDto) {
        Modulo modulo = buscarModulo(requestDto.moduloId());
        permiso.setClave(requestDto.clave());
        permiso.setNombre(requestDto.nombre());
        permiso.setModulo(modulo);
        permiso.setDescripcion(requestDto.descripcion());
        permiso.setEsSistema(Boolean.TRUE.equals(requestDto.esSistema()));
    }

    private Modulo buscarModulo(Integer id) {
        return moduloRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Modulo con id " + id + " no se encuentra"));
    }

    private Permiso buscarPermiso(Integer id) {
        return permisoRepository.findById(id)
                .filter(permiso -> permiso.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Permiso con id " + id + " no se encuentra"));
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
}
