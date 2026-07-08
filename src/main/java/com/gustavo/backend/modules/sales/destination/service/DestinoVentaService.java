package com.gustavo.backend.modules.sales.destination.service;

import com.gustavo.backend.modules.sales.destination.dto.DestinoVentaRequestDto;
import com.gustavo.backend.modules.sales.destination.dto.DestinoVentaResponseDto;

import java.util.List;

public interface DestinoVentaService {
    List<DestinoVentaResponseDto> listar(Boolean soloActivos);

    DestinoVentaResponseDto obtener(Integer id);

    DestinoVentaResponseDto crear(DestinoVentaRequestDto requestDto);

    DestinoVentaResponseDto actualizar(Integer id, DestinoVentaRequestDto requestDto);

    DestinoVentaResponseDto inactivar(Integer id);
}
