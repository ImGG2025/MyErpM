package com.gustavo.backend.modules.organization.empleado.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record EmpleadoRequestDto(
        @NotBlank(message = "El primer nombre es obligatorio")
        String primerNombre,
        String segundoNombre,
        @NotBlank(message = "El apellido paterno es obligatorio")
        String apellidoPaterno,
        @NotBlank(message = "El apellido materno es obligatorio")
        String apellidoMaterno,
        String fotoUrl,
        @NotBlank(message = "El DNI es obligatorio")
        String dni,
        String telefono,
        String direccion,
        String emailPersonal,
        LocalDate fechaNacimiento,
        @NotNull(message = "La fecha de ingreso es obligatoria")
        LocalDate fechaIngreso,
        LocalDate fechaCese,
        @NotNull(message = "La sede es obligatoria")
        Integer sedeId
) {
}
