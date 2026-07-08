package com.gustavo.backend.modules.sales.repository;

import com.gustavo.backend.modules.sales.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Integer> {
    Optional<Venta> findBySerieAndCorrelativo(String serie, Integer correlativo);

    List<Venta> findBySedeId(Integer sedeId);

    List<Venta> findByClienteId(Integer clienteId);

    List<Venta> findByUsuarioId(Integer usuarioId);

    List<Venta> findBySedeIdAndEstadoAndCreatedAtBetween(Integer sedeId, String estado, LocalDateTime inicio, LocalDateTime fin);

    @Query("select coalesce(sum(v.total), 0), count(v.id) from Venta v where v.estado = 'VIGENTE' and v.createdAt >= :inicio and v.createdAt < :fin")
    Object obtenerKpisVentas(LocalDateTime inicio, LocalDateTime fin);

    @Query("select v.sede.id, v.sede.nombre, coalesce(sum(v.total), 0) from Venta v where v.estado = 'VIGENTE' and v.createdAt >= :inicio and v.createdAt < :fin group by v.sede.id, v.sede.nombre order by sum(v.total) desc")
    List<Object[]> ventasPorSede(LocalDateTime inicio, LocalDateTime fin);
}
