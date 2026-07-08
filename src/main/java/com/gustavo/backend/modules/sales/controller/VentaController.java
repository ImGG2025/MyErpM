package com.gustavo.backend.modules.sales.controller;

import com.gustavo.backend.modules.sales.dto.VentaRequestDto;
import com.gustavo.backend.modules.sales.dto.VentaResponseDto;
import com.gustavo.backend.modules.sales.service.SalesService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ventas")
public class VentaController {
    private final SalesService salesService;

    public VentaController(SalesService salesService) {
        this.salesService = salesService;
    }

    @GetMapping
    public ResponseEntity<List<VentaResponseDto>> listarVentas(
            @RequestParam(required = false) Integer sedeId,
            @RequestParam(required = false) Integer clienteId,
            @RequestParam(required = false) Integer usuarioId
    ) {
        return ResponseEntity.ok(salesService.listarVentas(sedeId, clienteId, usuarioId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<VentaResponseDto> obtenerVenta(@PathVariable Integer id) {
        return ResponseEntity.ok(salesService.obtenerVenta(id));
    }

    @PostMapping
    public ResponseEntity<VentaResponseDto> registrarVenta(@Valid @RequestBody VentaRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(salesService.registrarVenta(requestDto));
    }

    @PatchMapping("/{id}/anular")
    public ResponseEntity<VentaResponseDto> anularVenta(
            @PathVariable Integer id,
            @RequestParam String motivo
    ) {
        return ResponseEntity.ok(salesService.anularVenta(id, motivo));
    }
}
