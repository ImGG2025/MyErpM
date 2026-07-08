package com.gustavo.backend.modules.sales.repository;

import com.gustavo.backend.modules.sales.model.VentaLote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VentaLoteRepository extends JpaRepository<VentaLote, Integer> {
    List<VentaLote> findByVentaDetalleId(Integer ventaDetalleId);
}
