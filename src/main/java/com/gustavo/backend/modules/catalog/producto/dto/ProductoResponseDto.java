package com.gustavo.backend.modules.catalog.producto.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductoResponseDto(
        Integer id,
        String sku,
        String nombre,
        String descripcion,
        Long precioCompra,
        String precioCompraDecimal,
        Long precioLista,
        String precioListaDecimal,
        Long precioVenta,
        String precioVentaDecimal,
        Long precioMinimo,
        String precioMinimoDecimal,
        Integer categoriaId,
        String categoriaNombre,
        Integer marcaId,
        String marcaNombre,
        Boolean requiereSerie,
        String slug,
        Boolean publicadoWeb,
        String caracteristicas,
        String especificaciones,
        String imagenes,
        Long precioOferta,
        String precioOfertaDecimal,
        Integer stockBase,
        BigDecimal calificacionPromedio,
        Integer conteoResenas,
        String tipoInventario,
        Boolean tieneVariantes,
        Boolean esDestacado,
        String infoGarantia,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
