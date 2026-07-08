package com.gustavo.backend.modules.inventory.model;

import com.gustavo.backend.common.enums.CondicionSerie;
import com.gustavo.backend.common.enums.EstadoUnidadProducto;
import com.gustavo.backend.modules.catalog.producto.model.Producto;
import com.gustavo.backend.modules.organization.sede.model.Sede;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "unidadproducto")
public class UnidadProducto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sede_id", nullable = false)
    private Sede sede;

    @Column(name = "numero_serie", nullable = false, unique = true)
    private String numeroSerie;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoUnidadProducto estado = EstadoUnidadProducto.DISPONIBLE;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CondicionSerie condicion = CondicionSerie.NUEVO;

    @Column(name = "ubicacion_actual")
    private String ubicacionActual;

    @Column(name = "venta_detalle_id")
    private Integer ventaDetalleId;

    @Column(name = "prestamo_id")
    private Integer prestamoId;

    @Column(name = "orden_compra_detalle_id")
    private Integer ordenCompraDetalleId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_id")
    private LoteInventario lote;

    @Column(name = "variante_id")
    private Integer varianteId;

    @Column(name = "fecha_garantia_inicio")
    private LocalDateTime fechaGarantiaInicio;

    @Column(name = "fecha_garantia_fin")
    private LocalDateTime fechaGarantiaFin;

    @Column(name = "historial_garantia", columnDefinition = "text")
    private String historialGarantia;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public UnidadProducto() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
    public Sede getSede() { return sede; }
    public void setSede(Sede sede) { this.sede = sede; }
    public String getNumeroSerie() { return numeroSerie; }
    public void setNumeroSerie(String numeroSerie) { this.numeroSerie = numeroSerie; }
    public EstadoUnidadProducto getEstado() { return estado; }
    public void setEstado(EstadoUnidadProducto estado) { this.estado = estado; }
    public CondicionSerie getCondicion() { return condicion; }
    public void setCondicion(CondicionSerie condicion) { this.condicion = condicion; }
    public String getUbicacionActual() { return ubicacionActual; }
    public void setUbicacionActual(String ubicacionActual) { this.ubicacionActual = ubicacionActual; }
    public Integer getVentaDetalleId() { return ventaDetalleId; }
    public void setVentaDetalleId(Integer ventaDetalleId) { this.ventaDetalleId = ventaDetalleId; }
    public Integer getPrestamoId() { return prestamoId; }
    public void setPrestamoId(Integer prestamoId) { this.prestamoId = prestamoId; }
    public Integer getOrdenCompraDetalleId() { return ordenCompraDetalleId; }
    public void setOrdenCompraDetalleId(Integer ordenCompraDetalleId) { this.ordenCompraDetalleId = ordenCompraDetalleId; }
    public LoteInventario getLote() { return lote; }
    public void setLote(LoteInventario lote) { this.lote = lote; }
    public Integer getVarianteId() { return varianteId; }
    public void setVarianteId(Integer varianteId) { this.varianteId = varianteId; }
    public LocalDateTime getFechaGarantiaInicio() { return fechaGarantiaInicio; }
    public void setFechaGarantiaInicio(LocalDateTime fechaGarantiaInicio) { this.fechaGarantiaInicio = fechaGarantiaInicio; }
    public LocalDateTime getFechaGarantiaFin() { return fechaGarantiaFin; }
    public void setFechaGarantiaFin(LocalDateTime fechaGarantiaFin) { this.fechaGarantiaFin = fechaGarantiaFin; }
    public String getHistorialGarantia() { return historialGarantia; }
    public void setHistorialGarantia(String historialGarantia) { this.historialGarantia = historialGarantia; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
