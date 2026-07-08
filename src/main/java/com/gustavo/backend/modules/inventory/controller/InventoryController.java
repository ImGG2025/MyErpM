package com.gustavo.backend.modules.inventory.controller;

import com.gustavo.backend.common.enums.EstadoUnidadProducto;
import com.gustavo.backend.modules.inventory.dto.LoteInventarioRequestDto;
import com.gustavo.backend.modules.inventory.dto.LoteInventarioResponseDto;
import com.gustavo.backend.modules.inventory.dto.MovimientoInventarioRequestDto;
import com.gustavo.backend.modules.inventory.dto.MovimientoInventarioResponseDto;
import com.gustavo.backend.modules.inventory.dto.StockSedeRequestDto;
import com.gustavo.backend.modules.inventory.dto.StockSedeResponseDto;
import com.gustavo.backend.modules.inventory.dto.UnidadProductoRequestDto;
import com.gustavo.backend.modules.inventory.dto.UnidadProductoResponseDto;
import com.gustavo.backend.modules.inventory.service.InventoryService;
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
@RequestMapping("/api/v1/inventario")
public class InventoryController {
    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/stock")
    public ResponseEntity<List<StockSedeResponseDto>> listarStock(
            @RequestParam(required = false) Integer productoId,
            @RequestParam(required = false) Integer sedeId
    ) {
        return ResponseEntity.ok(inventoryService.listarStock(productoId, sedeId));
    }

    @GetMapping("/stock/{id}")
    public ResponseEntity<StockSedeResponseDto> obtenerStock(@PathVariable Integer id) {
        return ResponseEntity.ok(inventoryService.obtenerStock(id));
    }

    @PostMapping("/stock")
    public ResponseEntity<StockSedeResponseDto> guardarStock(@Valid @RequestBody StockSedeRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(inventoryService.guardarStock(requestDto));
    }

    @PutMapping("/stock/{id}")
    public ResponseEntity<StockSedeResponseDto> actualizarStock(
            @PathVariable Integer id,
            @Valid @RequestBody StockSedeRequestDto requestDto
    ) {
        inventoryService.obtenerStock(id);
        return ResponseEntity.ok(inventoryService.guardarStock(requestDto));
    }

    @DeleteMapping("/stock/{id}")
    public ResponseEntity<Void> eliminarStock(@PathVariable Integer id) {
        inventoryService.eliminarStock(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/lotes")
    public ResponseEntity<List<LoteInventarioResponseDto>> listarLotes(
            @RequestParam(required = false) Integer productoId,
            @RequestParam(required = false) Integer sedeId,
            @RequestParam(required = false) Boolean soloDisponibles
    ) {
        return ResponseEntity.ok(inventoryService.listarLotes(productoId, sedeId, soloDisponibles));
    }

    @GetMapping("/lotes/{id}")
    public ResponseEntity<LoteInventarioResponseDto> obtenerLote(@PathVariable Integer id) {
        return ResponseEntity.ok(inventoryService.obtenerLote(id));
    }

    @PostMapping("/lotes")
    public ResponseEntity<LoteInventarioResponseDto> crearLote(@Valid @RequestBody LoteInventarioRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(inventoryService.crearLote(requestDto));
    }

    @PutMapping("/lotes/{id}")
    public ResponseEntity<LoteInventarioResponseDto> actualizarLote(
            @PathVariable Integer id,
            @Valid @RequestBody LoteInventarioRequestDto requestDto
    ) {
        return ResponseEntity.ok(inventoryService.actualizarLote(id, requestDto));
    }

    @DeleteMapping("/lotes/{id}")
    public ResponseEntity<Void> eliminarLote(@PathVariable Integer id) {
        inventoryService.eliminarLote(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/unidades")
    public ResponseEntity<List<UnidadProductoResponseDto>> listarUnidades(
            @RequestParam(required = false) Integer productoId,
            @RequestParam(required = false) Integer sedeId,
            @RequestParam(required = false) EstadoUnidadProducto estado
    ) {
        return ResponseEntity.ok(inventoryService.listarUnidades(productoId, sedeId, estado));
    }

    @GetMapping("/unidades/{id}")
    public ResponseEntity<UnidadProductoResponseDto> obtenerUnidad(@PathVariable Integer id) {
        return ResponseEntity.ok(inventoryService.obtenerUnidad(id));
    }

    @PostMapping("/unidades")
    public ResponseEntity<UnidadProductoResponseDto> crearUnidad(@Valid @RequestBody UnidadProductoRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(inventoryService.crearUnidad(requestDto));
    }

    @PutMapping("/unidades/{id}")
    public ResponseEntity<UnidadProductoResponseDto> actualizarUnidad(
            @PathVariable Integer id,
            @Valid @RequestBody UnidadProductoRequestDto requestDto
    ) {
        return ResponseEntity.ok(inventoryService.actualizarUnidad(id, requestDto));
    }

    @DeleteMapping("/unidades/{id}")
    public ResponseEntity<Void> eliminarUnidad(@PathVariable Integer id) {
        inventoryService.eliminarUnidad(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/movimientos")
    public ResponseEntity<List<MovimientoInventarioResponseDto>> listarMovimientos(
            @RequestParam(required = false) Integer productoId,
            @RequestParam(required = false) Integer sedeId,
            @RequestParam(required = false) Integer usuarioId
    ) {
        return ResponseEntity.ok(inventoryService.listarMovimientos(productoId, sedeId, usuarioId));
    }

    @GetMapping("/movimientos/{id}")
    public ResponseEntity<MovimientoInventarioResponseDto> obtenerMovimiento(@PathVariable Integer id) {
        return ResponseEntity.ok(inventoryService.obtenerMovimiento(id));
    }

    @PostMapping("/movimientos")
    public ResponseEntity<MovimientoInventarioResponseDto> crearMovimiento(@Valid @RequestBody MovimientoInventarioRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(inventoryService.crearMovimiento(requestDto));
    }

    @PutMapping("/movimientos/{id}")
    public ResponseEntity<MovimientoInventarioResponseDto> actualizarMovimiento(
            @PathVariable Integer id,
            @Valid @RequestBody MovimientoInventarioRequestDto requestDto
    ) {
        return ResponseEntity.ok(inventoryService.actualizarMovimiento(id, requestDto));
    }

    @DeleteMapping("/movimientos/{id}")
    public ResponseEntity<Void> eliminarMovimiento(@PathVariable Integer id) {
        inventoryService.eliminarMovimiento(id);
        return ResponseEntity.noContent().build();
    }
}
