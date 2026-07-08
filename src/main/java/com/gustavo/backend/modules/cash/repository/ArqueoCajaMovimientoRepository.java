package com.gustavo.backend.modules.cash.repository;

import com.gustavo.backend.modules.cash.model.ArqueoCajaMovimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArqueoCajaMovimientoRepository extends JpaRepository<ArqueoCajaMovimiento, Integer> {
    List<ArqueoCajaMovimiento> findByArqueoCajaId(Integer arqueoCajaId);
}
