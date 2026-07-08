package com.gustavo.backend.modules.identity.roles.controller;

import com.gustavo.backend.modules.identity.roles.dto.ModuloDto;
import com.gustavo.backend.modules.identity.roles.dto.PermisosEfectivosDto;
import com.gustavo.backend.modules.identity.roles.dto.RolRequestDto;
import com.gustavo.backend.modules.identity.roles.dto.RolResponseDto;
import com.gustavo.backend.modules.identity.roles.dto.UsuarioPermisoRequestDto;
import com.gustavo.backend.modules.identity.roles.dto.UsuarioPermisoResponseDto;
import com.gustavo.backend.modules.identity.roles.dto.UsuarioRolRequestDto;
import com.gustavo.backend.modules.identity.roles.dto.UsuarioRolResponseDto;
import com.gustavo.backend.modules.identity.roles.service.RolService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/roles")
public class RolController {
    private final RolService rolService;

    public RolController(RolService rolService) {
        this.rolService = rolService;
    }

    @GetMapping
    public List<RolResponseDto> listarRoles() {
        return rolService.listarRoles();
    }

    @GetMapping("/{id}")
    public RolResponseDto obtenerRol(@PathVariable Integer id) {
        return rolService.obtenerRol(id);
    }

    @PostMapping
    public ResponseEntity<RolResponseDto> crearRol(@Valid @RequestBody RolRequestDto rolRequestDto) {
        return new ResponseEntity<>(rolService.crearRol(rolRequestDto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public RolResponseDto actualizarRol(@PathVariable Integer id,
                                        @Valid @RequestBody RolRequestDto rolRequestDto) {
        return rolService.actualizarRol(id, rolRequestDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarRol(@PathVariable Integer id) {
        rolService.eliminarRol(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/modulos-permisos")
    public List<ModuloDto> obtenerMatrizModulosPermisos() {
        return rolService.obtenerMatrizModulosPermisos();
    }

    @PostMapping("/usuarios/{usuarioId}/overrides")
    public ResponseEntity<UsuarioPermisoResponseDto> guardarOverrideUsuario(
            @PathVariable Integer usuarioId,
            @Valid @RequestBody UsuarioPermisoRequestDto requestDto) {
        return new ResponseEntity<>(rolService.guardarOverrideUsuario(usuarioId, requestDto), HttpStatus.CREATED);
    }

    @GetMapping("/usuarios/{usuarioId}/permisos-efectivos")
    public PermisosEfectivosDto obtenerPermisosEfectivos(@PathVariable Integer usuarioId,
                                                         @RequestParam(required = false) Integer sedeId) {
        return rolService.obtenerPermisosEfectivos(usuarioId, sedeId);
    }

    @PostMapping("/usuarios/{usuarioId}/roles")
    public ResponseEntity<UsuarioRolResponseDto> asignarRolUsuario(
            @PathVariable Integer usuarioId,
            @Valid @RequestBody UsuarioRolRequestDto requestDto) {
        return new ResponseEntity<>(rolService.asignarRolUsuario(usuarioId, requestDto), HttpStatus.CREATED);
    }

    @DeleteMapping("/usuarios/{usuarioId}/roles/{rolId}")
    public ResponseEntity<Void> removerRolUsuario(
            @PathVariable Integer usuarioId,
            @PathVariable Integer rolId,
            @RequestParam(required = false) Integer sedeId) {
        rolService.removerRolUsuario(usuarioId, rolId, sedeId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/usuarios/{usuarioId}/roles")
    public List<UsuarioRolResponseDto> listarRolesUsuario(@PathVariable Integer usuarioId) {
        return rolService.listarRolesUsuario(usuarioId);
    }
}
