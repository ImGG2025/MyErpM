package com.gustavo.backend.modules.inventory.repository;

import com.gustavo.backend.modules.inventory.model.LoteInventario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoteInventarioRepository extends JpaRepository<LoteInventario, Integer> {
    List<LoteInventario> findByProductoIdAndSedeId(Integer productoId, Integer sedeId);

    List<LoteInventario> findByProductoIdAndSedeIdAndCantidadDisponibleGreaterThanOrderByFechaIngresoAsc(
            Integer productoId,
            Integer sedeId,
            Integer cantidadDisponible
    );
}
