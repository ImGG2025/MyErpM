package com.gustavo.backend.modules.sales.service;

import com.gustavo.backend.modules.sales.dto.ClienteRequestDto;
import com.gustavo.backend.modules.sales.dto.ClienteResponseDto;
import com.gustavo.backend.modules.sales.dto.VentaRequestDto;
import com.gustavo.backend.modules.sales.dto.VentaResponseDto;

import java.util.List;

public interface SalesService {
    List<ClienteResponseDto> listarClientes();
    ClienteResponseDto obtenerCliente(Integer id);
    ClienteResponseDto crearCliente(ClienteRequestDto requestDto);
    ClienteResponseDto actualizarCliente(Integer id, ClienteRequestDto requestDto);
    void eliminarCliente(Integer id);

    List<VentaResponseDto> listarVentas(Integer sedeId, Integer clienteId, Integer usuarioId);
    VentaResponseDto obtenerVenta(Integer id);
    VentaResponseDto registrarVenta(VentaRequestDto requestDto);
    VentaResponseDto anularVenta(Integer id, String motivo);
}
