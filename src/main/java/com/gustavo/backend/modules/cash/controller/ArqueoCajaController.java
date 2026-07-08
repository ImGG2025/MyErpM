package com.gustavo.backend.modules.cash.controller;

import com.gustavo.backend.modules.cash.dto.ArqueoAperturaRequestDto;
import com.gustavo.backend.modules.cash.dto.ArqueoCierreRequestDto;
import com.gustavo.backend.modules.cash.dto.ArqueoResponseDto;
import com.gustavo.backend.modules.cash.dto.MovimientoCajaRequestDto;
import com.gustavo.backend.modules.cash.service.CashService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/arqueos")
public class ArqueoCajaController {
    private final CashService cashService;

    public ArqueoCajaController(CashService cashService) {
        this.cashService = cashService;
    }

    @GetMapping
    public List<ArqueoResponseDto> listar(@RequestParam(required = false) Integer sedeId,
                                          @RequestParam(required = false) String estado) {
        return cashService.listarArqueos(sedeId, estado);
    }

    @GetMapping("/{id}")
    public ArqueoResponseDto obtener(@PathVariable Integer id) {
        return cashService.obtenerArqueo(id);
    }

    @PostMapping("/abrir")
    @ResponseStatus(HttpStatus.CREATED)
    public ArqueoResponseDto abrir(@Valid @RequestBody ArqueoAperturaRequestDto requestDto) {
        return cashService.abrirCaja(requestDto);
    }

    @PostMapping("/{id}/movimientos")
    @ResponseStatus(HttpStatus.CREATED)
    public ArqueoResponseDto registrarMovimiento(@PathVariable Integer id,
                                                 @Valid @RequestBody MovimientoCajaRequestDto requestDto) {
        return cashService.registrarMovimiento(id, requestDto);
    }

    @PostMapping("/{id}/cerrar")
    public ArqueoResponseDto cerrar(@PathVariable Integer id,
                                    @RequestBody(required = false) ArqueoCierreRequestDto requestDto) {
        return cashService.cerrarCaja(id, requestDto);
    }
}
