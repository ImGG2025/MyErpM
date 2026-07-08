package com.gustavo.backend.modules.sales.destination.dto;

import jakarta.validation.constraints.NotBlank;

public class DestinoVentaRequestDto {
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    private Boolean activo = true;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }
}
