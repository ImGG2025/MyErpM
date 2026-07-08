package com.gustavo.backend.modules.analytics.controller;

import com.gustavo.backend.modules.analytics.dto.DashboardKpiResponseDto;
import com.gustavo.backend.modules.analytics.dto.TopProductoDto;
import com.gustavo.backend.modules.analytics.dto.VentasSedeDto;
import com.gustavo.backend.modules.analytics.service.AnalyticsService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/analytics")
public class AnalyticsController {
    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/dashboard")
    public DashboardKpiResponseDto dashboard(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return analyticsService.obtenerDashboard(inicio, fin);
    }

    @GetMapping("/ventas-por-sede")
    public List<VentasSedeDto> ventasPorSede(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return analyticsService.ventasPorSede(inicio, fin);
    }

    @GetMapping("/top-productos")
    public List<TopProductoDto> topProductos(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin,
            @RequestParam(required = false) Integer limite) {
        return analyticsService.topProductos(inicio, fin, limite);
    }
}
