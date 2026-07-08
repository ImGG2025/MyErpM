package com.gustavo.backend.modules.catalog.producto.repository;

import com.gustavo.backend.modules.catalog.producto.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    List<Producto> findByDeletedAtIsNull();

    List<Producto> findByCategoriaIdAndDeletedAtIsNull(Integer categoriaId);

    List<Producto> findByMarcaIdAndDeletedAtIsNull(Integer marcaId);

    List<Producto> findByPublicadoWebTrueAndDeletedAtIsNull();

    Optional<Producto> findBySku(String sku);

    Optional<Producto> findBySlug(String slug);
}
