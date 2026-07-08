package com.gustavo.backend.modules.sales.dto;

import com.gustavo.backend.common.enums.EstadoPago;

import java.time.LocalDateTime;
import java.util.List;

public record VentaResponseDto(
        Integer id,
        String tipoDocumento,
        String numeroGuia,
        Long total,
        String totalDecimal,
        Long montoPagado,
        String montoPagadoDecimal,
        Long saldoPendiente,
        String saldoPendienteDecimal,
        EstadoPago estadoPago,
        String metodoPago,
        Integer clienteId,
        String clienteNombre,
        String clienteDocumento,
        Integer sedeId,
        String sedeNombre,
        Integer usuarioId,
        String usuarioUsername,
        Integer vendedorId,
        String vendedorUsername,
        String estado,
        String motivoAnulacion,
        String serie,
        Integer correlativo,
        Long gravada,
        Long igv,
        Integer destinoVentaId,
        String comentarios,
        List<VentaDetalleResponseDto> detalles,
        LocalDateTime createdAt
) {
}
