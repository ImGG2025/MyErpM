package com.gustavo.backend.modules.organization.empleado.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record EmpleadoResponseDto(
        Integer id,
        String primerNombre,
        String segundoNombre,
        String apellidoPaterno,
        String apellidoMaterno,
        String nombreCompleto,
        String fotoUrl,
        String dni,
        String telefono,
        String direccion,
        String emailPersonal,
        LocalDate fechaNacimiento,
        LocalDate fechaIngreso,
        LocalDate fechaCese,
        Integer sedeId,
        String sedeNombre,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
