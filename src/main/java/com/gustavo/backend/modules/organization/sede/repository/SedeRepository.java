package com.gustavo.backend.modules.organization.sede.repository;

import com.gustavo.backend.common.enums.EstadoGeneral;
import com.gustavo.backend.modules.organization.sede.model.Sede;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SedeRepository extends JpaRepository<Sede, Integer> {
    List<Sede> findByEstado(EstadoGeneral estado);

    List<Sede> findByEsVendibleTrue();
}
