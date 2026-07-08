package com.gustavo.backend.modules.identity.roles.repository;

import com.gustavo.backend.modules.identity.roles.model.Permiso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PermisoRepository extends JpaRepository<Permiso, Integer> {
    List<Permiso> findByModuloIdAndDeletedAtIsNull(Integer moduloId);

    List<Permiso> findByDeletedAtIsNull();

    Optional<Permiso> findByClave(String clave);
}
