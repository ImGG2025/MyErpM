package com.gustavo.backend.modules.identity.roles.repository;

import com.gustavo.backend.modules.identity.roles.model.UsuarioRol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRolRepository extends JpaRepository<UsuarioRol, Integer> {
    List<UsuarioRol> findByUsuarioId(Integer usuarioId);

    @Modifying
    @Query("delete from UsuarioRol ur where ur.usuario.id = :usuarioId")
    void deleteByUsuarioId(@Param("usuarioId") Integer usuarioId);

    @Query("""
            select ur from UsuarioRol ur
            where ur.usuario.id = :usuarioId
              and ur.rol.id = :rolId
              and (:sedeId is null and ur.sedeId is null or ur.sedeId = :sedeId)
            """)
    Optional<UsuarioRol> findByUsuarioIdAndRolIdAndSedeId(@Param("usuarioId") Integer usuarioId,
                                                          @Param("rolId") Integer rolId,
                                                          @Param("sedeId") Integer sedeId);

    @Query("""
            select ur from UsuarioRol ur
            join fetch ur.rol r
            left join fetch r.permisos rp
            left join fetch rp.permiso p
            where ur.usuario.id = :usuarioId
               and (:sedeId is null or ur.sedeId is null or ur.sedeId = :sedeId)
            """)
    List<UsuarioRol> findVigentesParaUsuarioYSede(@Param("usuarioId") Integer usuarioId,
                                                  @Param("sedeId") Integer sedeId);
}
