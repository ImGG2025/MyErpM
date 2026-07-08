package com.gustavo.backend.modules.documents.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class SerieRequestDto {
    @NotBlank(message = "El tipo es obligatorio")
    private String tipo;

    @NotBlank(message = "La serie es obligatoria")
    private String serie;

    @Min(value = 0, message = "El correlativo actual no puede ser negativo")
    private Integer correlativoActual = 0;

    private Integer sedeId;

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getSerie() { return serie; }
    public void setSerie(String serie) { this.serie = serie; }
    public Integer getCorrelativoActual() { return correlativoActual; }
    public void setCorrelativoActual(Integer correlativoActual) { this.correlativoActual = correlativoActual; }
    public Integer getSedeId() { return sedeId; }
    public void setSedeId(Integer sedeId) { this.sedeId = sedeId; }
}
