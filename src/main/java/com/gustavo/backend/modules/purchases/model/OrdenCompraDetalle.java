package com.gustavo.backend.modules.purchases.model;

import com.gustavo.backend.modules.catalog.producto.model.Producto;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "ordencompradetalle")
public class OrdenCompraDetalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "orden_compra_id", nullable = false)
    private OrdenCompra ordenCompra;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    @Column(name = "cantidad_pedida", nullable = false)
    private Integer cantidadPedida;

    @Column(name = "cantidad_recibida", nullable = false)
    private Integer cantidadRecibida = 0;

    @Column(name = "costo_unitario", nullable = false)
    private Long costoUnitario;

    @Column(name = "tiene_garantia", nullable = false)
    private Boolean tieneGarantia = false;

    @Column(name = "documento_garantia")
    private String documentoGarantia;

    @Column(name = "garantia_dias")
    private Integer garantiaDias;

    @Column(name = "fecha_venc_garantia")
    private LocalDateTime fechaVencGarantia;

    public OrdenCompraDetalle() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public OrdenCompra getOrdenCompra() { return ordenCompra; }
    public void setOrdenCompra(OrdenCompra ordenCompra) { this.ordenCompra = ordenCompra; }
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
    public Integer getCantidadPedida() { return cantidadPedida; }
    public void setCantidadPedida(Integer cantidadPedida) { this.cantidadPedida = cantidadPedida; }
    public Integer getCantidadRecibida() { return cantidadRecibida; }
    public void setCantidadRecibida(Integer cantidadRecibida) { this.cantidadRecibida = cantidadRecibida; }
    public Long getCostoUnitario() { return costoUnitario; }
    public void setCostoUnitario(Long costoUnitario) { this.costoUnitario = costoUnitario; }
    public Boolean getTieneGarantia() { return tieneGarantia; }
    public void setTieneGarantia(Boolean tieneGarantia) { this.tieneGarantia = tieneGarantia; }
    public String getDocumentoGarantia() { return documentoGarantia; }
    public void setDocumentoGarantia(String documentoGarantia) { this.documentoGarantia = documentoGarantia; }
    public Integer getGarantiaDias() { return garantiaDias; }
    public void setGarantiaDias(Integer garantiaDias) { this.garantiaDias = garantiaDias; }
    public LocalDateTime getFechaVencGarantia() { return fechaVencGarantia; }
    public void setFechaVencGarantia(LocalDateTime fechaVencGarantia) { this.fechaVencGarantia = fechaVencGarantia; }
}
