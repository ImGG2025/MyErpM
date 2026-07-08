package com.gustavo.backend.modules.purchases.controller;

import com.gustavo.backend.modules.purchases.dto.CompraRequestDto;
import com.gustavo.backend.modules.purchases.dto.CompraResponseDto;
import com.gustavo.backend.modules.purchases.service.PurchaseService;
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
@RequestMapping("/api/v1/compras")
public class CompraController {
    private final PurchaseService purchaseService;

    public CompraController(PurchaseService purchaseService) {
        this.purchaseService = purchaseService;
    }

    @GetMapping
    public ResponseEntity<List<CompraResponseDto>> listarCompras(
            @RequestParam(required = false) Integer sedeId,
            @RequestParam(required = false) Integer proveedorId,
            @RequestParam(required = false) Integer usuarioId
    ) {
        return ResponseEntity.ok(purchaseService.listarCompras(sedeId, proveedorId, usuarioId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompraResponseDto> obtenerCompra(@PathVariable Integer id) {
        return ResponseEntity.ok(purchaseService.obtenerCompra(id));
    }

    @PostMapping
    public ResponseEntity<CompraResponseDto> registrarCompra(@Valid @RequestBody CompraRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(purchaseService.registrarCompra(requestDto));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<CompraResponseDto> actualizarEstado(
            @PathVariable Integer id,
            @RequestParam String estado
    ) {
        return ResponseEntity.ok(purchaseService.actualizarEstado(id, estado));
    }
}
