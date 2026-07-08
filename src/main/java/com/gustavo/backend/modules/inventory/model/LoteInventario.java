package com.gustavo.backend.modules.inventory.model;

import com.gustavo.backend.modules.catalog.producto.model.Producto;
import com.gustavo.backend.modules.organization.sede.model.Sede;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "loteinventario")
public class LoteInventario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sede_id", nullable = false)
    private Sede sede;

    @Column(name = "orden_compra_detalle_id")
    private Integer ordenCompraDetalleId;

    @Column(name = "cantidad_original", nullable = false)
    private Integer cantidadOriginal;

    @Column(name = "cantidad_disponible", nullable = false)
    private Integer cantidadDisponible;

    @Column(name = "costo_unitario", nullable = false)
    private Long costoUnitario;

    @CreationTimestamp
    @Column(name = "fecha_ingreso", nullable = false, updatable = false)
    private LocalDateTime fechaIngreso;

    public LoteInventario() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
    public Sede getSede() { return sede; }
    public void setSede(Sede sede) { this.sede = sede; }
    public Integer getOrdenCompraDetalleId() { return ordenCompraDetalleId; }
    public void setOrdenCompraDetalleId(Integer ordenCompraDetalleId) { this.ordenCompraDetalleId = ordenCompraDetalleId; }
    public Integer getCantidadOriginal() { return cantidadOriginal; }
    public void setCantidadOriginal(Integer cantidadOriginal) { this.cantidadOriginal = cantidadOriginal; }
    public Integer getCantidadDisponible() { return cantidadDisponible; }
    public void setCantidadDisponible(Integer cantidadDisponible) { this.cantidadDisponible = cantidadDisponible; }
    public Long getCostoUnitario() { return costoUnitario; }
    public void setCostoUnitario(Long costoUnitario) { this.costoUnitario = costoUnitario; }
    public LocalDateTime getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(LocalDateTime fechaIngreso) { this.fechaIngreso = fechaIngreso; }
}
