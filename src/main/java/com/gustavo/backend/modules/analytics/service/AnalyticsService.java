package com.gustavo.backend.modules.analytics.service;

import com.gustavo.backend.modules.analytics.dto.DashboardKpiResponseDto;
import com.gustavo.backend.modules.analytics.dto.TopProductoDto;
import com.gustavo.backend.modules.analytics.dto.VentasSedeDto;

import java.time.LocalDate;
import java.util.List;

public interface AnalyticsService {
    DashboardKpiResponseDto obtenerDashboard(LocalDate inicio, LocalDate fin);

    List<VentasSedeDto> ventasPorSede(LocalDate inicio, LocalDate fin);

    List<TopProductoDto> topProductos(LocalDate inicio, LocalDate fin, Integer limite);
}
