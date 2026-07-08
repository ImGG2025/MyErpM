package com.gustavo.backend.modules.identity.usuario.controller;

import com.gustavo.backend.modules.identity.usuario.dto.UsuarioRequestDto;
import com.gustavo.backend.modules.identity.usuario.dto.UsuarioResponseDto;
import com.gustavo.backend.modules.identity.usuario.dto.UsuarioUpdateRequestDto;
import com.gustavo.backend.modules.identity.usuario.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;

@RestController
@RequestMapping("/api/v1/usuarios")
@PreAuthorize("hasAnyAuthority('ROLE_SUPER_ADMIN', 'admin.usuarios.permisos.gestionar')")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<UsuarioResponseDto> crear(@Valid @RequestBody UsuarioRequestDto usuarioRequestDto) {
        return new ResponseEntity<>(usuarioService.crearUsuario(usuarioRequestDto), HttpStatus.CREATED);
    }

    @GetMapping
    public List<UsuarioResponseDto> listarTodos() {
        return usuarioService.listarTodos();
    }

    @GetMapping("/{id}")
    public UsuarioResponseDto obtenerPorId(@PathVariable Integer id) {
        return usuarioService.obtenerPorId(id);
    }

    @PutMapping("/{id}")
    public UsuarioResponseDto actualizar(@PathVariable Integer id,
                                         @Valid @RequestBody UsuarioUpdateRequestDto usuarioUpdateRequestDto) {
        return usuarioService.actualizarUsuario(id, usuarioUpdateRequestDto);
    }

    @PatchMapping("/{id}/estado")
    public UsuarioResponseDto actualizarEstado(@PathVariable Integer id, @RequestParam String estado) {
        return usuarioService.actualizarEstado(id, estado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        usuarioService.eliminarUsuario(id);
        return ResponseEntity.noContent().build();
    }
}
