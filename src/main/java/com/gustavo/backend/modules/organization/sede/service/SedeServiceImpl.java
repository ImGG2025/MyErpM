package com.gustavo.backend.modules.organization.sede.service;

import com.gustavo.backend.common.enums.EstadoGeneral;
import com.gustavo.backend.common.enums.TipoAlmacen;
import com.gustavo.backend.exceptions.ResourceNotFoundException;
import com.gustavo.backend.modules.organization.sede.dto.SedeRequestDto;
import com.gustavo.backend.modules.organization.sede.dto.SedeResponseDto;
import com.gustavo.backend.modules.organization.sede.model.Sede;
import com.gustavo.backend.modules.organization.sede.repository.SedeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SedeServiceImpl implements SedeService {
    private final SedeRepository sedeRepository;

    public SedeServiceImpl(SedeRepository sedeRepository) {
        this.sedeRepository = sedeRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<SedeResponseDto> listarSedes() {
        return sedeRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SedeResponseDto obtenerPorId(Integer id) {
        return toResponseDto(buscarSede(id));
    }

    @Override
    @Transactional
    public SedeResponseDto crearSede(SedeRequestDto requestDto) {
        Sede sede = new Sede();
        aplicarDatos(sede, requestDto);
        sede.setEstado(EstadoGeneral.ACTIVO);
        return toResponseDto(sedeRepository.save(sede));
    }

    @Override
    @Transactional
    public SedeResponseDto actualizarSede(Integer id, SedeRequestDto requestDto) {
        Sede sede = buscarSede(id);
        aplicarDatos(sede, requestDto);
        return toResponseDto(sedeRepository.save(sede));
    }

    @Override
    @Transactional
    public SedeResponseDto actualizarEstado(Integer id, String estado) {
        Sede sede = buscarSede(id);
        sede.setEstado(parsearEstado(estado));
        return toResponseDto(sedeRepository.save(sede));
    }

    private Sede buscarSede(Integer id) {
        return sedeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sede con id " + id + " no se encuentra"));
    }

    private void aplicarDatos(Sede sede, SedeRequestDto requestDto) {
        sede.setNombre(requestDto.nombre());
        sede.setDireccion(requestDto.direccion());
        sede.setTelefono(requestDto.telefono());
        sede.setTipoAlmacen(requestDto.tipoAlmacen() == null ? TipoAlmacen.VENTA : requestDto.tipoAlmacen());
        sede.setEsVendible(requestDto.esVendible() == null || requestDto.esVendible());
        sede.setPublicadoWeb(Boolean.TRUE.equals(requestDto.publicadoWeb()));
    }

    private EstadoGeneral parsearEstado(String estado) {
        try {
            return EstadoGeneral.valueOf(estado.toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Estado de sede invalido: " + estado);
        }
    }

    private SedeResponseDto toResponseDto(Sede sede) {
        return new SedeResponseDto(
                sede.getId(),
                sede.getNombre(),
                sede.getDireccion(),
                sede.getTelefono(),
                sede.getEstado(),
                sede.getTipoAlmacen(),
                sede.getEsVendible(),
                sede.getPublicadoWeb(),
                sede.getCreatedAt(),
                sede.getUpdatedAt()
        );
    }
}
