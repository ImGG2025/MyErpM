package com.gustavo.backend.modules.reservations.repository;

import com.gustavo.backend.modules.reservations.model.ReservaDetalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservaDetalleRepository extends JpaRepository<ReservaDetalle, Integer> {
    List<ReservaDetalle> findByReservaId(Integer reservaId);
}
