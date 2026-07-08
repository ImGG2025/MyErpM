package com.gustavo.backend.modules.identity.roles.repository;

import com.gustavo.backend.modules.identity.roles.model.Modulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ModuloRepository extends JpaRepository<Modulo, Integer> {
    List<Modulo> findAllByOrderByOrdenAsc();

    Optional<Modulo> findByClave(String clave);
}
