package com.gustavo.backend.modules.documents.repository;

import com.gustavo.backend.common.enums.EstadoGeneral;
import com.gustavo.backend.modules.documents.model.SerieDocumento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SerieDocumentoRepository extends JpaRepository<SerieDocumento, Integer> {
    Optional<SerieDocumento> findByTipoAndSedeId(String tipo, Integer sedeId);

    Optional<SerieDocumento> findByTipoAndSerieAndSedeId(String tipo, String serie, Integer sedeId);

    List<SerieDocumento> findByEstado(EstadoGeneral estado);

    List<SerieDocumento> findBySedeId(Integer sedeId);
}
