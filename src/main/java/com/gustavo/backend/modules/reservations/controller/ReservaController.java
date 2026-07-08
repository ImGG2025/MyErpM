package com.gustavo.backend.modules.reservations.controller;

import com.gustavo.backend.modules.reservations.dto.ReservaRequestDto;
import com.gustavo.backend.modules.reservations.dto.ReservaResponseDto;
import com.gustavo.backend.modules.reservations.service.ReservationService;
import com.gustavo.backend.modules.sales.dto.VentaResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reservas")
public class ReservaController {
    private final ReservationService reservationService;

    public ReservaController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    public List<ReservaResponseDto> listar(@RequestParam(required = false) Integer sedeId,
                                           @RequestParam(required = false) Integer clienteId,
                                           @RequestParam(required = false) String estado) {
        return reservationService.listar(sedeId, clienteId, estado);
    }

    @GetMapping("/{id}")
    public ReservaResponseDto obtener(@PathVariable Integer id) {
        return reservationService.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservaResponseDto crear(@Valid @RequestBody ReservaRequestDto requestDto) {
        return reservationService.crear(requestDto);
    }

    @PatchMapping("/{id}/cancelar")
    public ReservaResponseDto cancelar(@PathVariable Integer id) {
        return reservationService.cancelar(id);
    }

    @PostMapping("/{id}/facturar")
    public VentaResponseDto facturar(@PathVariable Integer id,
                                     @RequestParam(required = false) String tipoDocumento,
                                     @RequestParam(required = false) String metodoPago,
                                     @RequestParam(required = false) Long montoPagado) {
        return reservationService.facturar(id, tipoDocumento, metodoPago, montoPagado);
    }
}
