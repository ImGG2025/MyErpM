package com.gustavo.backend.modules.identity.roles.controller;

import com.gustavo.backend.modules.identity.roles.dto.PermisoDto;
import com.gustavo.backend.modules.identity.roles.dto.PermisoRequestDto;
import com.gustavo.backend.modules.identity.roles.service.ModuloPermisoService;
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
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/permisos")
public class PermisoController {
    private final ModuloPermisoService moduloPermisoService;

    public PermisoController(ModuloPermisoService moduloPermisoService) {
        this.moduloPermisoService = moduloPermisoService;
    }

    @GetMapping
    public List<PermisoDto> listarPermisos() {
        return moduloPermisoService.listarPermisos();
    }

    @GetMapping("/{id}")
    public PermisoDto obtenerPermiso(@PathVariable Integer id) {
        return moduloPermisoService.obtenerPermiso(id);
    }

    @PostMapping
    public ResponseEntity<PermisoDto> crearPermiso(@Valid @RequestBody PermisoRequestDto requestDto) {
        return new ResponseEntity<>(moduloPermisoService.crearPermiso(requestDto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public PermisoDto actualizarPermiso(@PathVariable Integer id,
                                        @Valid @RequestBody PermisoRequestDto requestDto) {
        return moduloPermisoService.actualizarPermiso(id, requestDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPermiso(@PathVariable Integer id) {
        moduloPermisoService.eliminarPermiso(id);
        return ResponseEntity.noContent().build();
    }
}
