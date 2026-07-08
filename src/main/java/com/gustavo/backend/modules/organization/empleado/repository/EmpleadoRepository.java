package com.gustavo.backend.modules.organization.empleado.repository;

import com.gustavo.backend.modules.organization.empleado.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Integer> {
    Optional<Empleado> findByDni(String dni);

    List<Empleado> findBySedeId(Integer sedeId);
}
