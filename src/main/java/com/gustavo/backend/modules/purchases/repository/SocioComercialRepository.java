package com.gustavo.backend.modules.purchases.repository;

import com.gustavo.backend.modules.purchases.model.SocioComercial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SocioComercialRepository extends JpaRepository<SocioComercial, Integer> {
    List<SocioComercial> findByTipo(String tipo);

    Optional<SocioComercial> findByDocumento(String documento);
}
