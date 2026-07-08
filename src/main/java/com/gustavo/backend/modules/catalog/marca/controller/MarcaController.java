package com.gustavo.backend.modules.catalog.marca.controller;

import com.gustavo.backend.modules.catalog.marca.dto.MarcaRequestDto;
import com.gustavo.backend.modules.catalog.marca.dto.MarcaResponseDto;
import com.gustavo.backend.modules.catalog.marca.service.MarcaService;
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
@RequestMapping("/api/v1/marcas")
public class MarcaController {
    private final MarcaService marcaService;

    public MarcaController(MarcaService marcaService) {
        this.marcaService = marcaService;
    }

    @GetMapping
    public ResponseEntity<List<MarcaResponseDto>> listarMarcas(
            @RequestParam(required = false) Boolean publicadoWeb
    ) {
        return ResponseEntity.ok(marcaService.listarMarcas(publicadoWeb));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MarcaResponseDto> obtenerMarca(@PathVariable Integer id) {
        return ResponseEntity.ok(marcaService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<MarcaResponseDto> crearMarca(@Valid @RequestBody MarcaRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(marcaService.crearMarca(requestDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MarcaResponseDto> actualizarMarca(
            @PathVariable Integer id,
            @Valid @RequestBody MarcaRequestDto requestDto
    ) {
        return ResponseEntity.ok(marcaService.actualizarMarca(id, requestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMarca(@PathVariable Integer id) {
        marcaService.eliminarMarca(id);
        return ResponseEntity.noContent().build();
    }
}
