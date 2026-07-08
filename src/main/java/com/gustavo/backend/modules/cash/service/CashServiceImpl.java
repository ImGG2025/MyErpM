package com.gustavo.backend.modules.cash.service;

import com.gustavo.backend.common.money.MoneyUtils;
import com.gustavo.backend.exceptions.ResourceNotFoundException;
import com.gustavo.backend.modules.cash.dto.ArqueoAperturaRequestDto;
import com.gustavo.backend.modules.cash.dto.ArqueoCierreRequestDto;
import com.gustavo.backend.modules.cash.dto.ArqueoResponseDto;
import com.gustavo.backend.modules.cash.dto.MovimientoCajaRequestDto;
import com.gustavo.backend.modules.cash.dto.MovimientoCajaResponseDto;
import com.gustavo.backend.modules.cash.model.ArqueoCaja;
import com.gustavo.backend.modules.cash.model.ArqueoCajaMovimiento;
import com.gustavo.backend.modules.cash.repository.ArqueoCajaMovimientoRepository;
import com.gustavo.backend.modules.cash.repository.ArqueoCajaRepository;
import com.gustavo.backend.modules.identity.usuario.model.Usuario;
import com.gustavo.backend.modules.identity.usuario.repository.UsuarioRepository;
import com.gustavo.backend.modules.organization.sede.model.Sede;
import com.gustavo.backend.modules.organization.sede.repository.SedeRepository;
import com.gustavo.backend.modules.sales.model.Venta;
import com.gustavo.backend.modules.sales.repository.VentaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CashServiceImpl implements CashService {
    private final ArqueoCajaRepository arqueoCajaRepository;
    private final ArqueoCajaMovimientoRepository movimientoRepository;
    private final SedeRepository sedeRepository;
    private final UsuarioRepository usuarioRepository;
    private final VentaRepository ventaRepository;

    public CashServiceImpl(ArqueoCajaRepository arqueoCajaRepository,
                           ArqueoCajaMovimientoRepository movimientoRepository,
                           SedeRepository sedeRepository,
                           UsuarioRepository usuarioRepository,
                           VentaRepository ventaRepository) {
        this.arqueoCajaRepository = arqueoCajaRepository;
        this.movimientoRepository = movimientoRepository;
        this.sedeRepository = sedeRepository;
        this.usuarioRepository = usuarioRepository;
        this.ventaRepository = ventaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ArqueoResponseDto> listarArqueos(Integer sedeId, String estado) {
        List<ArqueoCaja> arqueos;
        if (sedeId != null && estado != null && !estado.isBlank()) {
            arqueos = arqueoCajaRepository.findBySedeIdAndEstado(sedeId, estado.toUpperCase());
        } else if (sedeId != null) {
            arqueos = arqueoCajaRepository.findBySedeId(sedeId);
        } else {
            arqueos = arqueoCajaRepository.findAll();
        }
        return arqueos.stream().map(this::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ArqueoResponseDto obtenerArqueo(Integer id) {
        return toResponse(buscarArqueo(id));
    }

    @Override
    @Transactional
    public ArqueoResponseDto abrirCaja(ArqueoAperturaRequestDto requestDto) {
        String turno = normalizarTurno(requestDto.getTurno());
        LocalDate fecha = LocalDate.now();
        arqueoCajaRepository.findBySedeIdAndFechaAndTurno(requestDto.getSedeId(), fecha, turno)
                .ifPresent(a -> {
                    throw new IllegalArgumentException("Ya existe un arqueo para la sede, fecha y turno indicados");
                });

        Sede sede = sedeRepository.findById(requestDto.getSedeId())
                .orElseThrow(() -> new ResourceNotFoundException("Sede no encontrada"));
        Usuario usuario = usuarioRepository.findById(requestDto.getUsuarioId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        ArqueoCaja arqueo = new ArqueoCaja();
        arqueo.setSede(sede);
        arqueo.setUsuario(usuario);
        arqueo.setFecha(fecha);
        arqueo.setTurno(turno);
        arqueo.setSaldoInicial(valor(requestDto.getSaldoInicial()));
        arqueo.setTotalEfectivo(valor(requestDto.getSaldoInicial()));
        return toResponse(arqueoCajaRepository.save(arqueo));
    }

    @Override
    @Transactional
    public ArqueoResponseDto registrarMovimiento(Integer arqueoId, MovimientoCajaRequestDto requestDto) {
        ArqueoCaja arqueo = buscarArqueo(arqueoId);
        validarAbierto(arqueo);

        String tipo = requestDto.getTipo().toUpperCase();
        if (!"INGRESO".equals(tipo) && !"EGRESO".equals(tipo)) {
            throw new IllegalArgumentException("El tipo de movimiento debe ser INGRESO o EGRESO");
        }

        ArqueoCajaMovimiento movimiento = new ArqueoCajaMovimiento();
        movimiento.setArqueoCaja(arqueo);
        movimiento.setTipo(tipo);
        movimiento.setConcepto(requestDto.getConcepto());
        movimiento.setMonto(requestDto.getMonto());
        movimiento.setMetodoPago(normalizarMetodoPago(requestDto.getMetodoPago()));
        movimientoRepository.save(movimiento);
        arqueo.getMovimientos().add(movimiento);

        Long montoFirmado = "EGRESO".equals(tipo) ? -requestDto.getMonto() : requestDto.getMonto();
        aplicarMontoPorMetodo(arqueo, movimiento.getMetodoPago(), montoFirmado);
        return toResponse(arqueoCajaRepository.save(arqueo));
    }

    @Override
    @Transactional
    public ArqueoResponseDto cerrarCaja(Integer arqueoId, ArqueoCierreRequestDto requestDto) {
        ArqueoCaja arqueo = buscarArqueo(arqueoId);
        validarAbierto(arqueo);

        LocalDateTime inicio = arqueo.getFecha().atStartOfDay();
        LocalDateTime fin = inicio.plusDays(1);
        List<Venta> ventas = ventaRepository.findBySedeIdAndEstadoAndCreatedAtBetween(
                arqueo.getSede().getId(), "VIGENTE", inicio, fin);

        arqueo.setTotalVentas(ventas.stream().mapToLong(v -> valor(v.getTotal())).sum());
        arqueo.setCantidadVentas(ventas.size());
        recalcularTotalesPorMetodo(arqueo, ventas);
        arqueo.setObservaciones(requestDto != null ? requestDto.getObservaciones() : null);
        arqueo.setEstado("CERRADO");
        arqueo.setCerradoAt(LocalDateTime.now());
        return toResponse(arqueoCajaRepository.save(arqueo));
    }

    private void recalcularTotalesPorMetodo(ArqueoCaja arqueo, List<Venta> ventas) {
        Long saldoInicial = valor(arqueo.getSaldoInicial());
        Long efectivoManual = sumarMovimientos(arqueo, "EFECTIVO");
        Long tarjetaManual = sumarMovimientos(arqueo, "TARJETA");
        Long transferenciaManual = sumarMovimientos(arqueo, "TRANSFERENCIA");
        Long yapeManual = sumarMovimientos(arqueo, "YAPE");
        Long otrosManual = sumarMovimientos(arqueo, "OTROS");

        arqueo.setTotalEfectivo(saldoInicial + efectivoManual + sumarVentas(ventas, "EFECTIVO"));
        arqueo.setTotalTarjeta(tarjetaManual + sumarVentas(ventas, "TARJETA"));
        arqueo.setTotalTransferencia(transferenciaManual + sumarVentas(ventas, "TRANSFERENCIA"));
        arqueo.setTotalYape(yapeManual + sumarVentas(ventas, "YAPE"));
        arqueo.setTotalOtros(otrosManual + sumarVentasOtros(ventas));
    }

    private Long sumarMovimientos(ArqueoCaja arqueo, String metodoPago) {
        return arqueo.getMovimientos().stream()
                .filter(m -> metodoPago.equals(normalizarMetodoPago(m.getMetodoPago())))
                .mapToLong(m -> "EGRESO".equals(m.getTipo()) ? -valor(m.getMonto()) : valor(m.getMonto()))
                .sum();
    }

    private Long sumarVentas(List<Venta> ventas, String metodoPago) {
        return ventas.stream()
                .filter(v -> metodoPago.equals(normalizarMetodoPago(v.getMetodoPago())))
                .mapToLong(v -> valor(v.getMontoPagado()))
                .sum();
    }

    private Long sumarVentasOtros(List<Venta> ventas) {
        return ventas.stream()
                .filter(v -> {
                    String metodo = normalizarMetodoPago(v.getMetodoPago());
                    return !"EFECTIVO".equals(metodo)
                            && !"TARJETA".equals(metodo)
                            && !"TRANSFERENCIA".equals(metodo)
                            && !"YAPE".equals(metodo);
                })
                .mapToLong(v -> valor(v.getMontoPagado()))
                .sum();
    }

    private void aplicarMontoPorMetodo(ArqueoCaja arqueo, String metodoPago, Long monto) {
        String metodo = normalizarMetodoPago(metodoPago);
        switch (metodo) {
            case "EFECTIVO" -> arqueo.setTotalEfectivo(valor(arqueo.getTotalEfectivo()) + monto);
            case "TARJETA" -> arqueo.setTotalTarjeta(valor(arqueo.getTotalTarjeta()) + monto);
            case "TRANSFERENCIA" -> arqueo.setTotalTransferencia(valor(arqueo.getTotalTransferencia()) + monto);
            case "YAPE" -> arqueo.setTotalYape(valor(arqueo.getTotalYape()) + monto);
            default -> arqueo.setTotalOtros(valor(arqueo.getTotalOtros()) + monto);
        }
    }

    private ArqueoCaja buscarArqueo(Integer id) {
        return arqueoCajaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Arqueo de caja no encontrado"));
    }

    private void validarAbierto(ArqueoCaja arqueo) {
        if (!"ABIERTO".equals(arqueo.getEstado())) {
            throw new IllegalArgumentException("Solo se puede modificar un arqueo abierto");
        }
    }

    private String normalizarTurno(String turno) {
        return (turno == null || turno.isBlank()) ? "DIA" : turno.trim().toUpperCase();
    }

    private String normalizarMetodoPago(String metodoPago) {
        return (metodoPago == null || metodoPago.isBlank()) ? "OTROS" : metodoPago.trim().toUpperCase();
    }

    private Long valor(Long monto) {
        return monto == null ? 0L : monto;
    }

    private ArqueoResponseDto toResponse(ArqueoCaja arqueo) {
        ArqueoResponseDto dto = new ArqueoResponseDto();
        dto.setId(arqueo.getId());
        dto.setSedeId(arqueo.getSede().getId());
        dto.setSedeNombre(arqueo.getSede().getNombre());
        dto.setUsuarioId(arqueo.getUsuario().getId());
        dto.setUsuarioUsername(arqueo.getUsuario().getUsername());
        dto.setFecha(arqueo.getFecha());
        dto.setTurno(arqueo.getTurno());
        dto.setSaldoInicial(arqueo.getSaldoInicial());
        dto.setSaldoInicialDecimal(MoneyUtils.centimosAString(arqueo.getSaldoInicial()));
        dto.setTotalEfectivo(arqueo.getTotalEfectivo());
        dto.setTotalEfectivoDecimal(MoneyUtils.centimosAString(arqueo.getTotalEfectivo()));
        dto.setTotalTarjeta(arqueo.getTotalTarjeta());
        dto.setTotalTarjetaDecimal(MoneyUtils.centimosAString(arqueo.getTotalTarjeta()));
        dto.setTotalTransferencia(arqueo.getTotalTransferencia());
        dto.setTotalTransferenciaDecimal(MoneyUtils.centimosAString(arqueo.getTotalTransferencia()));
        dto.setTotalYape(arqueo.getTotalYape());
        dto.setTotalYapeDecimal(MoneyUtils.centimosAString(arqueo.getTotalYape()));
        dto.setTotalOtros(arqueo.getTotalOtros());
        dto.setTotalOtrosDecimal(MoneyUtils.centimosAString(arqueo.getTotalOtros()));
        dto.setTotalVentas(arqueo.getTotalVentas());
        dto.setTotalVentasDecimal(MoneyUtils.centimosAString(arqueo.getTotalVentas()));
        dto.setCantidadVentas(arqueo.getCantidadVentas());
        dto.setEstado(arqueo.getEstado());
        dto.setObservaciones(arqueo.getObservaciones());
        dto.setCreatedAt(arqueo.getCreatedAt());
        dto.setCerradoAt(arqueo.getCerradoAt());
        dto.setMovimientos(arqueo.getMovimientos().stream().map(this::toMovimientoResponse).toList());
        return dto;
    }

    private MovimientoCajaResponseDto toMovimientoResponse(ArqueoCajaMovimiento movimiento) {
        MovimientoCajaResponseDto dto = new MovimientoCajaResponseDto();
        dto.setId(movimiento.getId());
        dto.setTipo(movimiento.getTipo());
        dto.setConcepto(movimiento.getConcepto());
        dto.setMonto(movimiento.getMonto());
        dto.setMontoDecimal(MoneyUtils.centimosAString(movimiento.getMonto()));
        dto.setMetodoPago(movimiento.getMetodoPago());
        dto.setCreatedAt(movimiento.getCreatedAt());
        return dto;
    }
}
