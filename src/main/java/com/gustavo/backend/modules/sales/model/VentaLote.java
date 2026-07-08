package com.gustavo.backend.modules.sales.model;

import com.gustavo.backend.modules.inventory.model.LoteInventario;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "ventalote")
public class VentaLote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "venta_detalle_id", nullable = false)
    private VentaDetalle ventaDetalle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_id", nullable = false)
    private LoteInventario lote;

    @Column(nullable = false)
    private Integer cantidad;

    public VentaLote() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public VentaDetalle getVentaDetalle() { return ventaDetalle; }
    public void setVentaDetalle(VentaDetalle ventaDetalle) { this.ventaDetalle = ventaDetalle; }
    public LoteInventario getLote() { return lote; }
    public void setLote(LoteInventario lote) { this.lote = lote; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
}
