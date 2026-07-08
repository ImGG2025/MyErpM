package com.gustavo.backend.modules.catalog.producto.controller;

import com.gustavo.backend.modules.catalog.producto.dto.ProductoRequestDto;
import com.gustavo.backend.modules.catalog.producto.dto.ProductoResponseDto;
import com.gustavo.backend.modules.catalog.producto.service.ProductoService;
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

import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {
    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_SUPER_ADMIN', 'productos.ver')")
    public ResponseEntity<List<ProductoResponseDto>> listarProductos(
            @RequestParam(required = false) Boolean publicadoWeb,
            @RequestParam(required = false) Integer categoriaId,
            @RequestParam(required = false) Integer marcaId
    ) {
        return ResponseEntity.ok(productoService.listarProductos(publicadoWeb, categoriaId, marcaId));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_SUPER_ADMIN', 'productos.ver')")
    public ResponseEntity<ProductoResponseDto> obtenerProducto(@PathVariable Integer id) {
        return ResponseEntity.ok(productoService.obtenerPorId(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_SUPER_ADMIN', 'productos.crear')")
    public ResponseEntity<ProductoResponseDto> crearProducto(@Valid @RequestBody ProductoRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productoService.crearProducto(requestDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_SUPER_ADMIN', 'productos.editar')")
    public ResponseEntity<ProductoResponseDto> actualizarProducto(
            @PathVariable Integer id,
            @Valid @RequestBody ProductoRequestDto requestDto
    ) {
        return ResponseEntity.ok(productoService.actualizarProducto(id, requestDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_SUPER_ADMIN', 'productos.eliminar')")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Integer id) {
        productoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }
}
