package com.gustavo.backend.modules.cash.service;

import com.gustavo.backend.modules.cash.dto.ArqueoAperturaRequestDto;
import com.gustavo.backend.modules.cash.dto.ArqueoCierreRequestDto;
import com.gustavo.backend.modules.cash.dto.ArqueoResponseDto;
import com.gustavo.backend.modules.cash.dto.MovimientoCajaRequestDto;

import java.util.List;

public interface CashService {
    List<ArqueoResponseDto> listarArqueos(Integer sedeId, String estado);

    ArqueoResponseDto obtenerArqueo(Integer id);

    ArqueoResponseDto abrirCaja(ArqueoAperturaRequestDto requestDto);

    ArqueoResponseDto registrarMovimiento(Integer arqueoId, MovimientoCajaRequestDto requestDto);

    ArqueoResponseDto cerrarCaja(Integer arqueoId, ArqueoCierreRequestDto requestDto);
}
