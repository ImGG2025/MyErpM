package com.gustavo.backend.modules.inventory.repository;

import com.gustavo.backend.modules.inventory.model.MovimientoInventario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovimientoInventarioRepository extends JpaRepository<MovimientoInventario, Integer> {
    List<MovimientoInventario> findBySedeId(Integer sedeId);

    List<MovimientoInventario> findByProductoId(Integer productoId);

    List<MovimientoInventario> findByUsuarioId(Integer usuarioId);
}
