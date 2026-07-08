package com.gustavo.backend.modules.cash.dto;

import java.time.LocalDateTime;

public class MovimientoCajaResponseDto {
    private Integer id;
    private String tipo;
    private String concepto;
    private Long monto;
    private String montoDecimal;
    private String metodoPago;
    private LocalDateTime createdAt;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getConcepto() { return concepto; }
    public void setConcepto(String concepto) { this.concepto = concepto; }
    public Long getMonto() { return monto; }
    public void setMonto(Long monto) { this.monto = monto; }
    public String getMontoDecimal() { return montoDecimal; }
    public void setMontoDecimal(String montoDecimal) { this.montoDecimal = montoDecimal; }
    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
