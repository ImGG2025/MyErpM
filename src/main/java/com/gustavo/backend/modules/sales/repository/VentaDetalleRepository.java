package com.gustavo.backend.modules.sales.repository;

import com.gustavo.backend.modules.sales.model.VentaDetalle;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface VentaDetalleRepository extends JpaRepository<VentaDetalle, Integer> {
    List<VentaDetalle> findByVentaId(Integer ventaId);

    @Query("select coalesce(sum(d.producto.precioCompra * d.cantidad), 0) from VentaDetalle d where d.venta.estado = 'VIGENTE' and d.venta.createdAt >= :inicio and d.venta.createdAt < :fin")
    Object obtenerCostoVentasEstimado(LocalDateTime inicio, LocalDateTime fin);

    @Query("select d.producto.id, d.producto.sku, d.producto.nombre, coalesce(sum(d.cantidad), 0), coalesce(sum(d.subtotal), 0) from VentaDetalle d where d.venta.estado = 'VIGENTE' and d.venta.createdAt >= :inicio and d.venta.createdAt < :fin group by d.producto.id, d.producto.sku, d.producto.nombre order by sum(d.cantidad) desc")
    List<Object[]> topProductos(LocalDateTime inicio, LocalDateTime fin, Pageable pageable);
}
