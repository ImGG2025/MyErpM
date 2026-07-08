package com.gustavo.backend.modules.organization.empleado.service;

import com.gustavo.backend.exceptions.ResourceNotFoundException;
import com.gustavo.backend.modules.organization.empleado.dto.EmpleadoRequestDto;
import com.gustavo.backend.modules.organization.empleado.dto.EmpleadoResponseDto;
import com.gustavo.backend.modules.organization.empleado.model.Empleado;
import com.gustavo.backend.modules.organization.empleado.repository.EmpleadoRepository;
import com.gustavo.backend.modules.organization.sede.model.Sede;
import com.gustavo.backend.modules.organization.sede.repository.SedeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Stream;

@Service
public class EmpleadoServiceImpl implements EmpleadoService {
    private final EmpleadoRepository empleadoRepository;
    private final SedeRepository sedeRepository;

    public EmpleadoServiceImpl(
            EmpleadoRepository empleadoRepository,
            SedeRepository sedeRepository
    ) {
        this.empleadoRepository = empleadoRepository;
        this.sedeRepository = sedeRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmpleadoResponseDto> listarEmpleados(Integer sedeId) {
        if (sedeId != null) {
            return empleadoRepository.findBySedeId(sedeId).stream().map(this::toResponseDto).toList();
        }
        return empleadoRepository.findAll().stream().map(this::toResponseDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EmpleadoResponseDto obtenerPorId(Integer id) {
        return toResponseDto(buscarEmpleado(id));
    }

    @Override
    @Transactional
    public EmpleadoResponseDto crearEmpleado(EmpleadoRequestDto requestDto) {
        empleadoRepository.findByDni(requestDto.dni())
                .ifPresent(empleado -> {
                    throw new IllegalArgumentException("Ya existe un empleado con DNI: " + requestDto.dni());
                });

        Empleado empleado = new Empleado();
        aplicarDatos(empleado, requestDto);
        return toResponseDto(empleadoRepository.save(empleado));
    }

    @Override
    @Transactional
    public EmpleadoResponseDto actualizarEmpleado(Integer id, EmpleadoRequestDto requestDto) {
        Empleado empleado = buscarEmpleado(id);
        empleadoRepository.findByDni(requestDto.dni())
                .filter(existente -> !existente.getId().equals(id))
                .ifPresent(existente -> {
                    throw new IllegalArgumentException("Ya existe un empleado con DNI: " + requestDto.dni());
                });

        aplicarDatos(empleado, requestDto);
        return toResponseDto(empleadoRepository.save(empleado));
    }

    private Empleado buscarEmpleado(Integer id) {
        return empleadoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado con id " + id + " no se encuentra"));
    }

    private Sede buscarSede(Integer id) {
        return sedeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sede con id " + id + " no se encuentra"));
    }

    private void aplicarDatos(Empleado empleado, EmpleadoRequestDto requestDto) {
        empleado.setPrimerNombre(requestDto.primerNombre());
        empleado.setSegundoNombre(requestDto.segundoNombre());
        empleado.setApellidoPaterno(requestDto.apellidoPaterno());
        empleado.setApellidoMaterno(requestDto.apellidoMaterno());
        empleado.setNombreCompleto(construirNombreCompleto(requestDto));
        empleado.setFotoUrl(requestDto.fotoUrl());
        empleado.setDni(requestDto.dni());
        empleado.setTelefono(requestDto.telefono());
        empleado.setDireccion(requestDto.direccion());
        empleado.setEmailPersonal(requestDto.emailPersonal());
        empleado.setFechaNacimiento(requestDto.fechaNacimiento());
        empleado.setFechaIngreso(requestDto.fechaIngreso());
        empleado.setFechaCese(requestDto.fechaCese());
        empleado.setSede(buscarSede(requestDto.sedeId()));
    }

    private String construirNombreCompleto(EmpleadoRequestDto requestDto) {
        return Stream.of(
                        requestDto.primerNombre(),
                        requestDto.segundoNombre(),
                        requestDto.apellidoPaterno(),
                        requestDto.apellidoMaterno()
                )
                .filter(valor -> valor != null && !valor.isBlank())
                .reduce((actual, siguiente) -> actual + " " + siguiente)
                .orElse("");
    }

    private EmpleadoResponseDto toResponseDto(Empleado empleado) {
        return new EmpleadoResponseDto(
                empleado.getId(),
                empleado.getPrimerNombre(),
                empleado.getSegundoNombre(),
                empleado.getApellidoPaterno(),
                empleado.getApellidoMaterno(),
                empleado.getNombreCompleto(),
                empleado.getFotoUrl(),
                empleado.getDni(),
                empleado.getTelefono(),
                empleado.getDireccion(),
                empleado.getEmailPersonal(),
                empleado.getFechaNacimiento(),
                empleado.getFechaIngreso(),
                empleado.getFechaCese(),
                empleado.getSede().getId(),
                empleado.getSede().getNombre(),
                empleado.getCreatedAt(),
                empleado.getUpdatedAt()
        );
    }
}
