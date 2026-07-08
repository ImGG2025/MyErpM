package com.gustavo.backend.modules.inventory.repository;

import com.gustavo.backend.common.enums.EstadoUnidadProducto;
import com.gustavo.backend.modules.inventory.model.UnidadProducto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UnidadProductoRepository extends JpaRepository<UnidadProducto, Integer> {
    Optional<UnidadProducto> findByNumeroSerie(String numeroSerie);

    List<UnidadProducto> findByProductoId(Integer productoId);

    List<UnidadProducto> findBySedeId(Integer sedeId);

    List<UnidadProducto> findByEstado(EstadoUnidadProducto estado);
}
