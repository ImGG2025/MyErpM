package com.gustavo.backend.modules.sales.destination.service;

import com.gustavo.backend.exceptions.ResourceNotFoundException;
import com.gustavo.backend.modules.sales.destination.dto.DestinoVentaRequestDto;
import com.gustavo.backend.modules.sales.destination.dto.DestinoVentaResponseDto;
import com.gustavo.backend.modules.sales.destination.model.DestinoVenta;
import com.gustavo.backend.modules.sales.destination.repository.DestinoVentaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DestinoVentaServiceImpl implements DestinoVentaService {
    private final DestinoVentaRepository destinoVentaRepository;

    public DestinoVentaServiceImpl(DestinoVentaRepository destinoVentaRepository) {
        this.destinoVentaRepository = destinoVentaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<DestinoVentaResponseDto> listar(Boolean soloActivos) {
        List<DestinoVenta> destinos = Boolean.TRUE.equals(soloActivos)
                ? destinoVentaRepository.findByActivoTrue()
                : destinoVentaRepository.findAll();
        return destinos.stream().map(this::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DestinoVentaResponseDto obtener(Integer id) {
        return toResponse(buscarDestino(id));
    }

    @Override
    @Transactional
    public DestinoVentaResponseDto crear(DestinoVentaRequestDto requestDto) {
        validarNombreDuplicado(null, requestDto.getNombre());
        DestinoVenta destino = new DestinoVenta();
        aplicarDatos(destino, requestDto);
        return toResponse(destinoVentaRepository.save(destino));
    }

    @Override
    @Transactional
    public DestinoVentaResponseDto actualizar(Integer id, DestinoVentaRequestDto requestDto) {
        DestinoVenta destino = buscarDestino(id);
        validarNombreDuplicado(id, requestDto.getNombre());
        aplicarDatos(destino, requestDto);
        return toResponse(destinoVentaRepository.save(destino));
    }

    @Override
    @Transactional
    public DestinoVentaResponseDto inactivar(Integer id) {
        DestinoVenta destino = buscarDestino(id);
        destino.setActivo(false);
        return toResponse(destinoVentaRepository.save(destino));
    }

    private void aplicarDatos(DestinoVenta destino, DestinoVentaRequestDto requestDto) {
        destino.setNombre(requestDto.getNombre().trim());
        destino.setActivo(requestDto.getActivo() == null || requestDto.getActivo());
    }

    private void validarNombreDuplicado(Integer idActual, String nombre) {
        destinoVentaRepository.findByNombreIgnoreCase(nombre.trim())
                .ifPresent(existente -> {
                    if (!existente.getId().equals(idActual)) {
                        throw new IllegalArgumentException("Ya existe un destino de venta con ese nombre");
                    }
                });
    }

    private DestinoVenta buscarDestino(Integer id) {
        return destinoVentaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Destino de venta no encontrado"));
    }

    private DestinoVentaResponseDto toResponse(DestinoVenta destino) {
        DestinoVentaResponseDto dto = new DestinoVentaResponseDto();
        dto.setId(destino.getId());
        dto.setNombre(destino.getNombre());
        dto.setActivo(destino.getActivo());
        dto.setCreatedAt(destino.getCreatedAt());
        dto.setUpdatedAt(destino.getUpdatedAt());
        return dto;
    }
}
