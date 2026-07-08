package com.gustavo.backend.modules.cash.repository;

import com.gustavo.backend.modules.cash.model.ArqueoCaja;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ArqueoCajaRepository extends JpaRepository<ArqueoCaja, Integer> {
    Optional<ArqueoCaja> findBySedeIdAndFechaAndTurno(Integer sedeId, LocalDate fecha, String turno);

    List<ArqueoCaja> findBySedeId(Integer sedeId);

    List<ArqueoCaja> findBySedeIdAndEstado(Integer sedeId, String estado);
}
