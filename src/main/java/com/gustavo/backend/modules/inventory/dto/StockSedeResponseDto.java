package com.gustavo.backend.modules.inventory.dto;

public record StockSedeResponseDto(
        Integer id,
        Integer productoId,
        String productoNombre,
        Integer sedeId,
        String sedeNombre,
        Integer cantidad
) {
}
