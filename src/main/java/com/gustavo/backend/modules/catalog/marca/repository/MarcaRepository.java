package com.gustavo.backend.modules.catalog.marca.repository;

import com.gustavo.backend.modules.catalog.marca.model.Marca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MarcaRepository extends JpaRepository<Marca, Integer> {
    List<Marca> findByDeletedAtIsNull();

    Optional<Marca> findByNombre(String nombre);

    Optional<Marca> findBySlug(String slug);

    List<Marca> findByPublicadoWebTrueAndDeletedAtIsNull();
}
