package com.gustavo.backend.modules.cash.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class ArqueoAperturaRequestDto {
    @NotNull(message = "La sede es obligatoria")
    private Integer sedeId;

    @NotNull(message = "El usuario es obligatorio")
    private Integer usuarioId;

    private String turno = "DIA";

    @Min(value = 0, message = "El saldo inicial no puede ser negativo")
    private Long saldoInicial = 0L;

    public Integer getSedeId() { return sedeId; }
    public void setSedeId(Integer sedeId) { this.sedeId = sedeId; }
    public Integer getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Integer usuarioId) { this.usuarioId = usuarioId; }
    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }
    public Long getSaldoInicial() { return saldoInicial; }
    public void setSaldoInicial(Long saldoInicial) { this.saldoInicial = saldoInicial; }
}
