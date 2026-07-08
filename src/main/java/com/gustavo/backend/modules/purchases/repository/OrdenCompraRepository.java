package com.gustavo.backend.modules.purchases.repository;

import com.gustavo.backend.modules.purchases.model.OrdenCompra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrdenCompraRepository extends JpaRepository<OrdenCompra, Integer> {
    List<OrdenCompra> findBySedeId(Integer sedeId);

    List<OrdenCompra> findByProveedorId(Integer proveedorId);

    List<OrdenCompra> findByUsuarioId(Integer usuarioId);
}
