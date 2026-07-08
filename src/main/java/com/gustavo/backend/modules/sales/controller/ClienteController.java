package com.gustavo.backend.modules.sales.controller;

import com.gustavo.backend.modules.sales.dto.ClienteRequestDto;
import com.gustavo.backend.modules.sales.dto.ClienteResponseDto;
import com.gustavo.backend.modules.sales.service.SalesService;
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

import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;

@RestController
@RequestMapping("/api/v1/clientes")
public class ClienteController {
    private final SalesService salesService;

    public ClienteController(SalesService salesService) {
        this.salesService = salesService;
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_SUPER_ADMIN', 'clientes.ver')")
    public ResponseEntity<List<ClienteResponseDto>> listarClientes() {
        return ResponseEntity.ok(salesService.listarClientes());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_SUPER_ADMIN', 'clientes.ver')")
    public ResponseEntity<ClienteResponseDto> obtenerCliente(@PathVariable Integer id) {
        return ResponseEntity.ok(salesService.obtenerCliente(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_SUPER_ADMIN', 'clientes.crear')")
    public ResponseEntity<ClienteResponseDto> crearCliente(@Valid @RequestBody ClienteRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(salesService.crearCliente(requestDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_SUPER_ADMIN', 'clientes.editar')")
    public ResponseEntity<ClienteResponseDto> actualizarCliente(
            @PathVariable Integer id,
            @Valid @RequestBody ClienteRequestDto requestDto
    ) {
        return ResponseEntity.ok(salesService.actualizarCliente(id, requestDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_SUPER_ADMIN', 'clientes.eliminar')")
    public ResponseEntity<Void> eliminarCliente(@PathVariable Integer id) {
        salesService.eliminarCliente(id);
        return ResponseEntity.noContent().build();
    }
}
