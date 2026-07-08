package com.gustavo.backend.modules.reservations.repository;

import com.gustavo.backend.modules.reservations.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Integer> {
    Optional<Reserva> findByCodigo(String codigo);

    List<Reserva> findByEstado(String estado);

    List<Reserva> findBySedeId(Integer sedeId);

    List<Reserva> findByClienteId(Integer clienteId);

    List<Reserva> findByFechaExpiracionBeforeAndEstado(LocalDateTime fecha, String estado);
}
