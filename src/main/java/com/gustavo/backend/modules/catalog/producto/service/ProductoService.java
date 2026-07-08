package com.gustavo.backend.modules.catalog.producto.service;

import com.gustavo.backend.modules.catalog.producto.dto.ProductoRequestDto;
import com.gustavo.backend.modules.catalog.producto.dto.ProductoResponseDto;

import java.util.List;

public interface ProductoService {
    List<ProductoResponseDto> listarProductos(Boolean publicadoWeb, Integer categoriaId, Integer marcaId);

    ProductoResponseDto obtenerPorId(Integer id);

    ProductoResponseDto crearProducto(ProductoRequestDto requestDto);

    ProductoResponseDto actualizarProducto(Integer id, ProductoRequestDto requestDto);

    void eliminarProducto(Integer id);
}
