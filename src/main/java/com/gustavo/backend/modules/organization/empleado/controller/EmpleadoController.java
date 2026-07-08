package com.gustavo.backend.modules.organization.empleado.controller;

import com.gustavo.backend.modules.organization.empleado.dto.EmpleadoRequestDto;
import com.gustavo.backend.modules.organization.empleado.dto.EmpleadoResponseDto;
import com.gustavo.backend.modules.organization.empleado.service.EmpleadoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
@RequestMapping("/api/v1/empleados")
public class EmpleadoController {
    private final EmpleadoService empleadoService;

    public EmpleadoController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    @GetMapping
    public ResponseEntity<List<EmpleadoResponseDto>> listarEmpleados(
            @RequestParam(required = false) Integer sedeId
    ) {
        return ResponseEntity.ok(empleadoService.listarEmpleados(sedeId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmpleadoResponseDto> obtenerEmpleado(@PathVariable Integer id) {
        return ResponseEntity.ok(empleadoService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<EmpleadoResponseDto> crearEmpleado(@Valid @RequestBody EmpleadoRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(empleadoService.crearEmpleado(requestDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmpleadoResponseDto> actualizarEmpleado(
            @PathVariable Integer id,
            @Valid @RequestBody EmpleadoRequestDto requestDto
    ) {
        return ResponseEntity.ok(empleadoService.actualizarEmpleado(id, requestDto));
    }

}
