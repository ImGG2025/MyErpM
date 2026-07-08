package com.gustavo.backend.modules.cash.model;

import com.gustavo.backend.modules.identity.usuario.model.Usuario;
import com.gustavo.backend.modules.organization.sede.model.Sede;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "arqueocaja", uniqueConstraints = @UniqueConstraint(columnNames = {"sede_id", "fecha", "turno"}))
public class ArqueoCaja {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sede_id", nullable = false)
    private Sede sede;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(nullable = false)
    private String turno = "DIA";

    @Column(name = "saldo_inicial", nullable = false)
    private Long saldoInicial = 0L;

    @Column(name = "total_efectivo", nullable = false)
    private Long totalEfectivo = 0L;

    @Column(name = "total_tarjeta", nullable = false)
    private Long totalTarjeta = 0L;

    @Column(name = "total_transferencia", nullable = false)
    private Long totalTransferencia = 0L;

    @Column(name = "total_yape", nullable = false)
    private Long totalYape = 0L;

    @Column(name = "total_otros", nullable = false)
    private Long totalOtros = 0L;

    @Column(name = "total_ventas", nullable = false)
    private Long totalVentas = 0L;

    @Column(name = "cantidad_ventas", nullable = false)
    private Integer cantidadVentas = 0;

    @Column(nullable = false)
    private String estado = "ABIERTO";

    @Column(columnDefinition = "text")
    private String observaciones;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "cerrado_at")
    private LocalDateTime cerradoAt;

    @OneToMany(mappedBy = "arqueoCaja", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ArqueoCajaMovimiento> movimientos = new ArrayList<>();

    public ArqueoCaja() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Sede getSede() { return sede; }
    public void setSede(Sede sede) { this.sede = sede; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }
    public Long getSaldoInicial() { return saldoInicial; }
    public void setSaldoInicial(Long saldoInicial) { this.saldoInicial = saldoInicial; }
    public Long getTotalEfectivo() { return totalEfectivo; }
    public void setTotalEfectivo(Long totalEfectivo) { this.totalEfectivo = totalEfectivo; }
    public Long getTotalTarjeta() { return totalTarjeta; }
    public void setTotalTarjeta(Long totalTarjeta) { this.totalTarjeta = totalTarjeta; }
    public Long getTotalTransferencia() { return totalTransferencia; }
    public void setTotalTransferencia(Long totalTransferencia) { this.totalTransferencia = totalTransferencia; }
    public Long getTotalYape() { return totalYape; }
    public void setTotalYape(Long totalYape) { this.totalYape = totalYape; }
    public Long getTotalOtros() { return totalOtros; }
    public void setTotalOtros(Long totalOtros) { this.totalOtros = totalOtros; }
    public Long getTotalVentas() { return totalVentas; }
    public void setTotalVentas(Long totalVentas) { this.totalVentas = totalVentas; }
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
    public List<ArqueoCajaMovimiento> getMovimientos() { return movimientos; }
    public void setMovimientos(List<ArqueoCajaMovimiento> movimientos) { this.movimientos = movimientos; }
}
