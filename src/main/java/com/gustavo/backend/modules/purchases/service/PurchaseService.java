package com.gustavo.backend.modules.purchases.service;

import com.gustavo.backend.modules.purchases.dto.CompraRequestDto;
import com.gustavo.backend.modules.purchases.dto.CompraResponseDto;
import com.gustavo.backend.modules.purchases.dto.ProveedorRequestDto;
import com.gustavo.backend.modules.purchases.dto.ProveedorResponseDto;

import java.util.List;

public interface PurchaseService {
    List<ProveedorResponseDto> listarProveedores();
    ProveedorResponseDto obtenerProveedor(Integer id);
    ProveedorResponseDto crearProveedor(ProveedorRequestDto requestDto);
    ProveedorResponseDto actualizarProveedor(Integer id, ProveedorRequestDto requestDto);

    List<CompraResponseDto> listarCompras(Integer sedeId, Integer proveedorId, Integer usuarioId);
    CompraResponseDto obtenerCompra(Integer id);
    CompraResponseDto registrarCompra(CompraRequestDto requestDto);
    CompraResponseDto actualizarEstado(Integer id, String estado);
}
