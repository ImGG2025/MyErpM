package com.gustavo.backend.modules.identity.roles.repository;

import com.gustavo.backend.modules.identity.roles.model.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RolRepository extends JpaRepository<Rol, Integer> {
    Optional<Rol> findByNombre(String nombre);

    List<Rol> findByDeletedAtIsNull();
}
