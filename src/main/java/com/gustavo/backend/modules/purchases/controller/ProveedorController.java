package com.gustavo.backend.modules.purchases.controller;

import com.gustavo.backend.modules.purchases.dto.ProveedorRequestDto;
import com.gustavo.backend.modules.purchases.dto.ProveedorResponseDto;
import com.gustavo.backend.modules.purchases.service.PurchaseService;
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
@RequestMapping("/api/v1/proveedores")
public class ProveedorController {
    private final PurchaseService purchaseService;

    public ProveedorController(PurchaseService purchaseService) {
        this.purchaseService = purchaseService;
    }

    @GetMapping
    public ResponseEntity<List<ProveedorResponseDto>> listarProveedores() {
        return ResponseEntity.ok(purchaseService.listarProveedores());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProveedorResponseDto> obtenerProveedor(@PathVariable Integer id) {
        return ResponseEntity.ok(purchaseService.obtenerProveedor(id));
    }

    @PostMapping
    public ResponseEntity<ProveedorResponseDto> crearProveedor(@Valid @RequestBody ProveedorRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(purchaseService.crearProveedor(requestDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProveedorResponseDto> actualizarProveedor(
            @PathVariable Integer id,
            @Valid @RequestBody ProveedorRequestDto requestDto
    ) {
        return ResponseEntity.ok(purchaseService.actualizarProveedor(id, requestDto));
    }
}
