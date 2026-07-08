package com.gustavo.backend.modules.documents.dto;

import com.gustavo.backend.common.enums.EstadoGeneral;

import java.time.LocalDateTime;

public class SerieResponseDto {
    private Integer id;
    private String tipo;
    private String serie;
    private Integer correlativoActual;
    private Integer siguienteCorrelativo;
    private Integer sedeId;
    private String sedeNombre;
    private EstadoGeneral estado;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getSerie() { return serie; }
    public void setSerie(String serie) { this.serie = serie; }
    public Integer getCorrelativoActual() { return correlativoActual; }
    public void setCorrelativoActual(Integer correlativoActual) { this.correlativoActual = correlativoActual; }
    public Integer getSiguienteCorrelativo() { return siguienteCorrelativo; }
    public void setSiguienteCorrelativo(Integer siguienteCorrelativo) { this.siguienteCorrelativo = siguienteCorrelativo; }
    public Integer getSedeId() { return sedeId; }
    public void setSedeId(Integer sedeId) { this.sedeId = sedeId; }
    public String getSedeNombre() { return sedeNombre; }
    public void setSedeNombre(String sedeNombre) { this.sedeNombre = sedeNombre; }
    public EstadoGeneral getEstado() { return estado; }
    public void setEstado(EstadoGeneral estado) { this.estado = estado; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
