package com.gustavo.backend.modules.organization.empleado.service;

import com.gustavo.backend.modules.organization.empleado.dto.EmpleadoRequestDto;
import com.gustavo.backend.modules.organization.empleado.dto.EmpleadoResponseDto;

import java.util.List;

public interface EmpleadoService {
    List<EmpleadoResponseDto> listarEmpleados(Integer sedeId);

    EmpleadoResponseDto obtenerPorId(Integer id);

    EmpleadoResponseDto crearEmpleado(EmpleadoRequestDto requestDto);

    EmpleadoResponseDto actualizarEmpleado(Integer id, EmpleadoRequestDto requestDto);
}
