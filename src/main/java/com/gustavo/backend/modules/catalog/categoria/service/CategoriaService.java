package com.gustavo.backend.modules.catalog.categoria.service;

import com.gustavo.backend.modules.catalog.categoria.dto.CategoriaRequestDto;
import com.gustavo.backend.modules.catalog.categoria.dto.CategoriaResponseDto;

import java.util.List;

public interface CategoriaService {
    List<CategoriaResponseDto> listarCategorias(Boolean publicadoWeb);

    CategoriaResponseDto obtenerPorId(Integer id);

    CategoriaResponseDto crearCategoria(CategoriaRequestDto requestDto);

    CategoriaResponseDto actualizarCategoria(Integer id, CategoriaRequestDto requestDto);

    void eliminarCategoria(Integer id);
}
