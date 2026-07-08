package com.gustavo.backend.modules.inventory.repository;

import com.gustavo.backend.modules.inventory.model.StockSede;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StockSedeRepository extends JpaRepository<StockSede, Integer> {
    Optional<StockSede> findByProductoIdAndSedeId(Integer productoId, Integer sedeId);

    List<StockSede> findBySedeId(Integer sedeId);

    List<StockSede> findByProductoId(Integer productoId);
}
