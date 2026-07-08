package com.gustavo.backend.modules.reservations.service;

import com.gustavo.backend.modules.reservations.dto.ReservaRequestDto;
import com.gustavo.backend.modules.reservations.dto.ReservaResponseDto;
import com.gustavo.backend.modules.sales.dto.VentaResponseDto;

import java.util.List;

public interface ReservationService {
    List<ReservaResponseDto> listar(Integer sedeId, Integer clienteId, String estado);

    ReservaResponseDto obtener(Integer id);

    ReservaResponseDto crear(ReservaRequestDto requestDto);

    ReservaResponseDto cancelar(Integer id);

    VentaResponseDto facturar(Integer id, String tipoDocumento, String metodoPago, Long montoPagado);
}
