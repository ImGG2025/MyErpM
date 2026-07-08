package com.gustavo.backend.modules.identity.roles.controller;

import com.gustavo.backend.modules.identity.roles.dto.ModuloDto;
import com.gustavo.backend.modules.identity.roles.dto.ModuloRequestDto;
import com.gustavo.backend.modules.identity.roles.service.ModuloPermisoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/modulos")
public class ModuloController {
    private final ModuloPermisoService moduloPermisoService;

    public ModuloController(ModuloPermisoService moduloPermisoService) {
        this.moduloPermisoService = moduloPermisoService;
    }

    @GetMapping
    public List<ModuloDto> listarModulos() {
        return moduloPermisoService.listarModulos();
    }

    @GetMapping("/{id}")
    public ModuloDto obtenerModulo(@PathVariable Integer id) {
        return moduloPermisoService.obtenerModulo(id);
    }

    @PostMapping
    public ResponseEntity<ModuloDto> crearModulo(@Valid @RequestBody ModuloRequestDto requestDto) {
        return new ResponseEntity<>(moduloPermisoService.crearModulo(requestDto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ModuloDto actualizarModulo(@PathVariable Integer id,
                                      @Valid @RequestBody ModuloRequestDto requestDto) {
        return moduloPermisoService.actualizarModulo(id, requestDto);
    }
}
