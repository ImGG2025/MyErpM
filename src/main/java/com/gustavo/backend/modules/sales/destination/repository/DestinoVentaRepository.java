package com.gustavo.backend.modules.sales.destination.repository;

import com.gustavo.backend.modules.sales.destination.model.DestinoVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DestinoVentaRepository extends JpaRepository<DestinoVenta, Integer> {
    List<DestinoVenta> findByActivoTrue();

    Optional<DestinoVenta> findByNombreIgnoreCase(String nombre);
}
