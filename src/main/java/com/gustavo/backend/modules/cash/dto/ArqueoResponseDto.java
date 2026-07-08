package com.gustavo.backend.modules.cash.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class ArqueoResponseDto {
    private Integer id;
    private Integer sedeId;
    private String sedeNombre;
    private Integer usuarioId;
    private String usuarioUsername;
    private LocalDate fecha;
    private String turno;
    private Long saldoInicial;
    private String saldoInicialDecimal;
    private Long totalEfectivo;
    private String totalEfectivoDecimal;
    private Long totalTarjeta;
    private String totalTarjetaDecimal;
    private Long totalTransferencia;
    private String totalTransferenciaDecimal;
    private Long totalYape;
    private String totalYapeDecimal;
    private Long totalOtros;
    private String totalOtrosDecimal;
    private Long totalVentas;
    private String totalVentasDecimal;
    private Integer cantidadVentas;
    private String estado;
    private String observaciones;
    private LocalDateTime createdAt;
    private LocalDateTime cerradoAt;
    private List<MovimientoCajaResponseDto> movimientos;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getSedeId() { return sedeId; }
    public void setSedeId(Integer sedeId) { this.sedeId = sedeId; }
    public String getSedeNombre() { return sedeNombre; }
    public void setSedeNombre(String sedeNombre) { this.sedeNombre = sedeNombre; }
    public Integer getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Integer usuarioId) { this.usuarioId = usuarioId; }
    public String getUsuarioUsername() { return usuarioUsername; }
    public void setUsuarioUsername(String usuarioUsername) { this.usuarioUsername = usuarioUsername; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }
    public Long getSaldoInicial() { return saldoInicial; }
    public void setSaldoInicial(Long saldoInicial) { this.saldoInicial = saldoInicial; }
    public String getSaldoInicialDecimal() { return saldoInicialDecimal; }
    public void setSaldoInicialDecimal(String saldoInicialDecimal) { this.saldoInicialDecimal = saldoInicialDecimal; }
    public Long getTotalEfectivo() { return totalEfectivo; }
    public void setTotalEfectivo(Long totalEfectivo) { this.totalEfectivo = totalEfectivo; }
    public String getTotalEfectivoDecimal() { return totalEfectivoDecimal; }
    public void setTotalEfectivoDecimal(String totalEfectivoDecimal) { this.totalEfectivoDecimal = totalEfectivoDecimal; }
    public Long getTotalTarjeta() { return totalTarjeta; }
    public void setTotalTarjeta(Long totalTarjeta) { this.totalTarjeta = totalTarjeta; }
    public String getTotalTarjetaDecimal() { return totalTarjetaDecimal; }
    public void setTotalTarjetaDecimal(String totalTarjetaDecimal) { this.totalTarjetaDecimal = totalTarjetaDecimal; }
    public Long getTotalTransferencia() { return totalTransferencia; }
    public void setTotalTransferencia(Long totalTransferencia) { this.totalTransferencia = totalTransferencia; }
    public String getTotalTransferenciaDecimal() { return totalTransferenciaDecimal; }
    public void setTotalTransferenciaDecimal(String totalTransferenciaDecimal) { this.totalTransferenciaDecimal = totalTransferenciaDecimal; }
    public Long getTotalYape() { return totalYape; }
    public void setTotalYape(Long totalYape) { this.totalYape = totalYape; }
    public String getTotalYapeDecimal() { return totalYapeDecimal; }
    public void setTotalYapeDecimal(String totalYapeDecimal) { this.totalYapeDecimal = totalYapeDecimal; }
    public Long getTotalOtros() { return totalOtros; }
    public void setTotalOtros(Long totalOtros) { this.totalOtros = totalOtros; }
    public String getTotalOtrosDecimal() { return totalOtrosDecimal; }
    public void setTotalOtrosDecimal(String totalOtrosDecimal) { this.totalOtrosDecimal = totalOtrosDecimal; }
    public Long getTotalVentas() { return totalVentas; }
    public void setTotalVentas(Long totalVentas) { this.totalVentas = totalVentas; }
    public String getTotalVentasDecimal() { return totalVentasDecimal; }
    public void setTotalVentasDecimal(String totalVentasDecimal) { this.totalVentasDecimal = totalVentasDecimal; }
    public Integer getCantidadVentas() { return cantidadVentas; }
    public void setCantidadVentas(Integer cantidadVentas) { this.cantidadVentas = cantidadVentas; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getCerradoAt() { return cerradoAt; }
    public void setCerradoAt(LocalDateTime cerradoAt) { this.cerradoAt = cerradoAt; }
    public List<MovimientoCajaResponseDto> getMovimientos() { return movimientos; }
    public void setMovimientos(List<MovimientoCajaResponseDto> movimientos) { this.movimientos = movimientos; }
}
