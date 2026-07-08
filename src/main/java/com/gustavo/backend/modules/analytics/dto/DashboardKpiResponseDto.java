package com.gustavo.backend.modules.analytics.dto;

public record DashboardKpiResponseDto(
        Long totalVentas,
        String totalVentasDecimal,
        Long totalGanancia,
        String totalGananciaDecimal,
        Long cantidadPedidos,
        Long ticketPromedio,
        String ticketPromedioDecimal
) {
}
