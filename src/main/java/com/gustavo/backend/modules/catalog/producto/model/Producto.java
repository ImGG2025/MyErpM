package com.gustavo.backend.modules.catalog.producto.model;

import com.gustavo.backend.modules.catalog.categoria.model.Categoria;
import com.gustavo.backend.modules.catalog.marca.model.Marca;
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
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "producto")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true)
    private String sku;

    @Column(nullable = false)
    private String nombre;

    @Column(columnDefinition = "text")
    private String descripcion;

    @Column(name = "precio_compra", nullable = false)
    private Long precioCompra;

    @Column(name = "precio_lista", nullable = false)
    private Long precioLista;

    @Column(name = "precio_venta")
    private Long precioVenta;

    @Column(name = "precio_minimo")
    private Long precioMinimo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "marca_id", nullable = false)
    private Marca marca;

    @Column(name = "requiere_serie", nullable = false)
    private Boolean requiereSerie = true;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(unique = true)
    private String slug;

    @Column(name = "publicado_web", nullable = false)
    private Boolean publicadoWeb = false;

    @Column(columnDefinition = "text")
    private String caracteristicas;

    @Column(columnDefinition = "text")
    private String especificaciones;

    @Column(columnDefinition = "text")
    private String imagenes;

    @Column(name = "precio_oferta")
    private Long precioOferta;

    @Column(name = "stock_base")
    private Integer stockBase = 0;

    @Column(name = "calificacion_promedio", precision = 3, scale = 2)
    private BigDecimal calificacionPromedio = BigDecimal.ZERO;

    @Column(name = "conteo_resenas")
    private Integer conteoResenas = 0;

    @Column(name = "tipo_inventario", nullable = false)
    private String tipoInventario = "simple";

    @Column(name = "tiene_variantes", nullable = false)
    private Boolean tieneVariantes = false;

    @Column(name = "es_destacado")
    private Boolean esDestacado = false;

    @Column(name = "info_garantia", columnDefinition = "text")
    private String infoGarantia;

    public Producto() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public Long getPrecioCompra() { return precioCompra; }
    public void setPrecioCompra(Long precioCompra) { this.precioCompra = precioCompra; }
    public Long getPrecioLista() { return precioLista; }
    public void setPrecioLista(Long precioLista) { this.precioLista = precioLista; }
    public Long getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(Long precioVenta) { this.precioVenta = precioVenta; }
    public Long getPrecioMinimo() { return precioMinimo; }
    public void setPrecioMinimo(Long precioMinimo) { this.precioMinimo = precioMinimo; }
    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    public Marca getMarca() { return marca; }
    public void setMarca(Marca marca) { this.marca = marca; }
    public Boolean getRequiereSerie() { return requiereSerie; }
    public void setRequiereSerie(Boolean requiereSerie) { this.requiereSerie = requiereSerie; }
    public LocalDateTime getDeletedAt() { return deletedAt; }
    public void setDeletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }
    public Boolean getPublicadoWeb() { return publicadoWeb; }
    public void setPublicadoWeb(Boolean publicadoWeb) { this.publicadoWeb = publicadoWeb; }
    public String getCaracteristicas() { return caracteristicas; }
    public void setCaracteristicas(String caracteristicas) { this.caracteristicas = caracteristicas; }
    public String getEspecificaciones() { return especificaciones; }
    public void setEspecificaciones(String especificaciones) { this.especificaciones = especificaciones; }
    public String getImagenes() { return imagenes; }
    public void setImagenes(String imagenes) { this.imagenes = imagenes; }
    public Long getPrecioOferta() { return precioOferta; }
    public void setPrecioOferta(Long precioOferta) { this.precioOferta = precioOferta; }
    public Integer getStockBase() { return stockBase; }
    public void setStockBase(Integer stockBase) { this.stockBase = stockBase; }
    public BigDecimal getCalificacionPromedio() { return calificacionPromedio; }
    public void setCalificacionPromedio(BigDecimal calificacionPromedio) { this.calificacionPromedio = calificacionPromedio; }
    public Integer getConteoResenas() { return conteoResenas; }
    public void setConteoResenas(Integer conteoResenas) { this.conteoResenas = conteoResenas; }
    public String getTipoInventario() { return tipoInventario; }
    public void setTipoInventario(String tipoInventario) { this.tipoInventario = tipoInventario; }
    public Boolean getTieneVariantes() { return tieneVariantes; }
    public void setTieneVariantes(Boolean tieneVariantes) { this.tieneVariantes = tieneVariantes; }
    public Boolean getEsDestacado() { return esDestacado; }
    public void setEsDestacado(Boolean esDestacado) { this.esDestacado = esDestacado; }
    public String getInfoGarantia() { return infoGarantia; }
    public void setInfoGarantia(String infoGarantia) { this.infoGarantia = infoGarantia; }
}
