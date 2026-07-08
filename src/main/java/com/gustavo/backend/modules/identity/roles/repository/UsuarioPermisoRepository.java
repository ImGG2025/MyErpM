package com.gustavo.backend.modules.identity.roles.repository;

import com.gustavo.backend.modules.identity.roles.model.UsuarioPermiso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioPermisoRepository extends JpaRepository<UsuarioPermiso, Integer> {
    List<UsuarioPermiso> findByUsuarioId(Integer usuarioId);

    @Modifying
    @Query("delete from UsuarioPermiso up where up.usuario.id = :usuarioId")
    void deleteByUsuarioId(@Param("usuarioId") Integer usuarioId);

    Optional<UsuarioPermiso> findByUsuarioIdAndPermisoIdAndSedeId(Integer usuarioId, Integer permisoId, Integer sedeId);

    @Query("""
            select up from UsuarioPermiso up
            join fetch up.permiso p
            where up.usuario.id = :usuarioId
              and (:sedeId is null or up.sedeId is null or up.sedeId = :sedeId)
              and (up.expiraEn is null or up.expiraEn > :ahora)
            """)
    List<UsuarioPermiso> findOverridesVigentes(@Param("usuarioId") Integer usuarioId,
                                               @Param("sedeId") Integer sedeId,
                                               @Param("ahora") LocalDateTime ahora);
}
