package com.gustavo.backend.modules.cash.model;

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
@Table(name = "arqueocajamovimiento")
public class ArqueoCajaMovimiento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "arqueo_caja_id", nullable = false)
    private ArqueoCaja arqueoCaja;

    @Column(nullable = false)
    private String tipo;

    @Column(nullable = false)
    private String concepto;

    @Column(nullable = false)
    private Long monto;

    @Column(name = "metodo_pago")
    private String metodoPago;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public ArqueoCajaMovimiento() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public ArqueoCaja getArqueoCaja() { return arqueoCaja; }
    public void setArqueoCaja(ArqueoCaja arqueoCaja) { this.arqueoCaja = arqueoCaja; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getConcepto() { return concepto; }
    public void setConcepto(String concepto) { this.concepto = concepto; }
    public Long getMonto() { return monto; }
    public void setMonto(Long monto) { this.monto = monto; }
    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
