package com.gustavo.backend.modules.organization.sede.controller;

import com.gustavo.backend.modules.organization.sede.dto.SedeRequestDto;
import com.gustavo.backend.modules.organization.sede.dto.SedeResponseDto;
import com.gustavo.backend.modules.organization.sede.service.SedeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
@RequestMapping("/api/v1/sedes")
@PreAuthorize("hasAnyAuthority('ROLE_SUPER_ADMIN', 'admin.roles.ver')")
public class SedeController {
    private final SedeService sedeService;

    public SedeController(SedeService sedeService) {
        this.sedeService = sedeService;
    }

    @GetMapping
    public List<SedeResponseDto> listarSedes() {
        return sedeService.listarSedes();
    }

    @GetMapping("/{id}")
    public SedeResponseDto obtenerPorId(@PathVariable Integer id) {
        return sedeService.obtenerPorId(id);
    }

    @PostMapping
    public ResponseEntity<SedeResponseDto> crearSede(@Valid @RequestBody SedeRequestDto requestDto) {
        return new ResponseEntity<>(sedeService.crearSede(requestDto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public SedeResponseDto actualizarSede(@PathVariable Integer id,
                                          @Valid @RequestBody SedeRequestDto requestDto) {
        return sedeService.actualizarSede(id, requestDto);
    }

    @PatchMapping("/{id}/estado")
    public SedeResponseDto actualizarEstado(@PathVariable Integer id, @RequestParam String estado) {
        return sedeService.actualizarEstado(id, estado);
    }
}
