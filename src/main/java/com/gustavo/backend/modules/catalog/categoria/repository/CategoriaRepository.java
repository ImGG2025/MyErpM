package com.gustavo.backend.modules.catalog.categoria.repository;

import com.gustavo.backend.modules.catalog.categoria.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
    List<Categoria> findByDeletedAtIsNull();

    Optional<Categoria> findByNombre(String nombre);

    Optional<Categoria> findBySlug(String slug);

    List<Categoria> findByPublicadoWebTrueAndDeletedAtIsNull();
}
