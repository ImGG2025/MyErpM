package com.gustavo.backend.modules.organization.sede.service;

import com.gustavo.backend.modules.organization.sede.dto.SedeRequestDto;
import com.gustavo.backend.modules.organization.sede.dto.SedeResponseDto;

import java.util.List;

public interface SedeService {
    List<SedeResponseDto> listarSedes();

    SedeResponseDto obtenerPorId(Integer id);

    SedeResponseDto crearSede(SedeRequestDto requestDto);

    SedeResponseDto actualizarSede(Integer id, SedeRequestDto requestDto);

    SedeResponseDto actualizarEstado(Integer id, String estado);
}
