package com.gustavo.backend.modules.analytics.service;

import com.gustavo.backend.common.money.MoneyUtils;
import com.gustavo.backend.modules.analytics.dto.DashboardKpiResponseDto;
import com.gustavo.backend.modules.analytics.dto.TopProductoDto;
import com.gustavo.backend.modules.analytics.dto.VentasSedeDto;
import com.gustavo.backend.modules.sales.repository.VentaDetalleRepository;
import com.gustavo.backend.modules.sales.repository.VentaRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AnalyticsServiceImpl implements AnalyticsService {
    private final VentaRepository ventaRepository;
    private final VentaDetalleRepository ventaDetalleRepository;

    public AnalyticsServiceImpl(VentaRepository ventaRepository,
                                VentaDetalleRepository ventaDetalleRepository) {
        this.ventaRepository = ventaRepository;
        this.ventaDetalleRepository = ventaDetalleRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public DashboardKpiResponseDto obtenerDashboard(LocalDate inicio, LocalDate fin) {
        LocalDateTime desde = desde(inicio);
        LocalDateTime hasta = hasta(fin);
        Object[] ventas = normalizarFila(ventaRepository.obtenerKpisVentas(desde, hasta));
        Object[] costo = normalizarFila(ventaDetalleRepository.obtenerCostoVentasEstimado(desde, hasta));

        Long totalVentas = toLong(ventas[0]);
        Long cantidadPedidos = toLong(ventas[1]);
        Long costoEstimado = toLong(costo[0]);
        Long totalGanancia = totalVentas - costoEstimado;
        Long ticketPromedio = cantidadPedidos == 0 ? 0L : totalVentas / cantidadPedidos;
        return new DashboardKpiResponseDto(
                totalVentas,
                MoneyUtils.centimosAString(totalVentas),
                totalGanancia,
                MoneyUtils.centimosAString(totalGanancia),
                cantidadPedidos,
                ticketPromedio,
                MoneyUtils.centimosAString(ticketPromedio)
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<VentasSedeDto> ventasPorSede(LocalDate inicio, LocalDate fin) {
        return ventaRepository.ventasPorSede(desde(inicio), hasta(fin)).stream()
                .map(row -> new VentasSedeDto(
                        toInteger(row[0]),
                        (String) row[1],
                        toLong(row[2]),
                        MoneyUtils.centimosAString(toLong(row[2]))
                ))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<TopProductoDto> topProductos(LocalDate inicio, LocalDate fin, Integer limite) {
        int size = limite == null || limite < 1 ? 10 : limite;
        return ventaDetalleRepository.topProductos(desde(inicio), hasta(fin), PageRequest.of(0, size)).stream()
                .map(row -> new TopProductoDto(
                        toInteger(row[0]),
                        (String) row[1],
                        (String) row[2],
                        toLong(row[3]),
                        toLong(row[4]),
                        MoneyUtils.centimosAString(toLong(row[4]))
                ))
                .toList();
    }

    private LocalDateTime desde(LocalDate inicio) {
        return (inicio == null ? LocalDate.now().withDayOfMonth(1) : inicio).atStartOfDay();
    }

    private LocalDateTime hasta(LocalDate fin) {
        return (fin == null ? LocalDate.now() : fin).plusDays(1).atStartOfDay();
    }

    private Object[] normalizarFila(Object result) {
        if (result instanceof Object[] row) {
            return row;
        }
        return new Object[] {0L, 0L};
    }

    private Long toLong(Object value) {
        if (value == null) {
            return 0L;
        }
        if (value instanceof Number number) {
            return number.longValue();
        }
        return Long.parseLong(value.toString());
    }

    private Integer toInteger(Object value) {
        if (value instanceof Number number) {
            return number.intValue();
        }
        return Integer.parseInt(value.toString());
    }
}
