package com.gustavo.backend.modules.purchases.repository;

import com.gustavo.backend.modules.purchases.model.OrdenCompraDetalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrdenCompraDetalleRepository extends JpaRepository<OrdenCompraDetalle, Integer> {
    List<OrdenCompraDetalle> findByOrdenCompraId(Integer ordenCompraId);
}
