package com.gustavo.backend.modules.documents.service;

import com.gustavo.backend.common.enums.EstadoGeneral;
import com.gustavo.backend.modules.documents.dto.SerieRequestDto;
import com.gustavo.backend.modules.documents.dto.SerieResponseDto;

import java.util.List;

public interface DocumentoService {
    List<SerieResponseDto> listarSeries(Integer sedeId, EstadoGeneral estado);

    SerieResponseDto obtenerSerie(Integer id);

    SerieResponseDto crearSerie(SerieRequestDto requestDto);

    SerieResponseDto actualizarSerie(Integer id, SerieRequestDto requestDto);

    SerieResponseDto actualizarEstado(Integer id, EstadoGeneral estado);

    SerieResponseDto generarSiguiente(Integer id);
}
