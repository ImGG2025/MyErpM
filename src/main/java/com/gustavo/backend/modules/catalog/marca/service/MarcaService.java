package com.gustavo.backend.modules.catalog.marca.service;

import com.gustavo.backend.modules.catalog.marca.dto.MarcaRequestDto;
import com.gustavo.backend.modules.catalog.marca.dto.MarcaResponseDto;

import java.util.List;

public interface MarcaService {
    List<MarcaResponseDto> listarMarcas(Boolean publicadoWeb);

    MarcaResponseDto obtenerPorId(Integer id);

    MarcaResponseDto crearMarca(MarcaRequestDto requestDto);

    MarcaResponseDto actualizarMarca(Integer id, MarcaRequestDto requestDto);

    void eliminarMarca(Integer id);
}
