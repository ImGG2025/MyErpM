package com.gustavo.backend.modules.catalog.producto.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record ProductoRequestDto(
        @NotBlank(message = "El SKU es obligatorio")
        String sku,
        @NotBlank(message = "El nombre del producto es obligatorio")
        String nombre,
        String descripcion,
        @NotNull(message = "El precio de compra es obligatorio")
        @PositiveOrZero(message = "El precio de compra no puede ser negativo")
        Long precioCompra,
        @NotNull(message = "El precio de lista es obligatorio")
        @PositiveOrZero(message = "El precio de lista no puede ser negativo")
        Long precioLista,
        Long precioVenta,
        Long precioMinimo,
        @NotNull(message = "La categoria es obligatoria")
        Integer categoriaId,
        @NotNull(message = "La marca es obligatoria")
        Integer marcaId,
        Boolean requiereSerie,
        String slug,
        Boolean publicadoWeb,
        String caracteristicas,
        String especificaciones,
        String imagenes,
        Long precioOferta,
        Integer stockBase,
        BigDecimal calificacionPromedio,
        Integer conteoResenas,
        String tipoInventario,
        Boolean tieneVariantes,
        Boolean esDestacado,
        String infoGarantia
) {
}
