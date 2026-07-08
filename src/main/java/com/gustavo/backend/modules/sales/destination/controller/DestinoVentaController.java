package com.gustavo.backend.modules.sales.destination.controller;

import com.gustavo.backend.modules.sales.destination.dto.DestinoVentaRequestDto;
import com.gustavo.backend.modules.sales.destination.dto.DestinoVentaResponseDto;
import com.gustavo.backend.modules.sales.destination.service.DestinoVentaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/destinos-venta")
public class DestinoVentaController {
    private final DestinoVentaService destinoVentaService;

    public DestinoVentaController(DestinoVentaService destinoVentaService) {
        this.destinoVentaService = destinoVentaService;
    }

    @GetMapping
    public List<DestinoVentaResponseDto> listar(@RequestParam(defaultValue = "false") Boolean soloActivos) {
        return destinoVentaService.listar(soloActivos);
    }

    @GetMapping("/{id}")
    public DestinoVentaResponseDto obtener(@PathVariable Integer id) {
        return destinoVentaService.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DestinoVentaResponseDto crear(@Valid @RequestBody DestinoVentaRequestDto requestDto) {
        return destinoVentaService.crear(requestDto);
    }

    @PutMapping("/{id}")
    public DestinoVentaResponseDto actualizar(@PathVariable Integer id,
                                              @Valid @RequestBody DestinoVentaRequestDto requestDto) {
        return destinoVentaService.actualizar(id, requestDto);
    }

    @DeleteMapping("/{id}")
    public DestinoVentaResponseDto eliminar(@PathVariable Integer id) {
        return destinoVentaService.inactivar(id);
    }
}
