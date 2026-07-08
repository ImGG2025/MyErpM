package com.gustavo.backend.modules.catalog.marca.service;

import com.gustavo.backend.exceptions.ResourceNotFoundException;
import com.gustavo.backend.modules.catalog.marca.dto.MarcaRequestDto;
import com.gustavo.backend.modules.catalog.marca.dto.MarcaResponseDto;
import com.gustavo.backend.modules.catalog.marca.model.Marca;
import com.gustavo.backend.modules.catalog.marca.repository.MarcaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MarcaServiceImpl implements MarcaService {
    private final MarcaRepository marcaRepository;

    public MarcaServiceImpl(MarcaRepository marcaRepository) {
        this.marcaRepository = marcaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<MarcaResponseDto> listarMarcas(Boolean publicadoWeb) {
        if (Boolean.TRUE.equals(publicadoWeb)) {
            return marcaRepository.findByPublicadoWebTrueAndDeletedAtIsNull()
                    .stream()
                    .map(this::toResponseDto)
                    .toList();
        }
        return marcaRepository.findByDeletedAtIsNull()
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public MarcaResponseDto obtenerPorId(Integer id) {
        return toResponseDto(buscarMarca(id));
    }

    @Override
    @Transactional
    public MarcaResponseDto crearMarca(MarcaRequestDto requestDto) {
        validarNombreUnico(requestDto.nombre(), null);
        validarSlugUnico(requestDto.slug(), null);

        Marca marca = new Marca();
        aplicarDatos(marca, requestDto);
        return toResponseDto(marcaRepository.save(marca));
    }

    @Override
    @Transactional
    public MarcaResponseDto actualizarMarca(Integer id, MarcaRequestDto requestDto) {
        Marca marca = buscarMarca(id);
        validarNombreUnico(requestDto.nombre(), id);
        validarSlugUnico(requestDto.slug(), id);

        aplicarDatos(marca, requestDto);
        return toResponseDto(marcaRepository.save(marca));
    }

    @Override
    @Transactional
    public void eliminarMarca(Integer id) {
        Marca marca = buscarMarca(id);
        marca.setDeletedAt(LocalDateTime.now());
        marcaRepository.save(marca);
    }

    private Marca buscarMarca(Integer id) {
        return marcaRepository.findById(id)
                .filter(marca -> marca.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Marca con id " + id + " no se encuentra"));
    }

    private void aplicarDatos(Marca marca, MarcaRequestDto requestDto) {
        marca.setNombre(requestDto.nombre());
        marca.setDescripcion(requestDto.descripcion());
        marca.setSlug(normalizarTextoOpcional(requestDto.slug()));
        marca.setImagen(requestDto.imagen());
        marca.setPublicadoWeb(requestDto.publicadoWeb() == null || requestDto.publicadoWeb());
    }

    private void validarNombreUnico(String nombre, Integer idActual) {
        marcaRepository.findByNombre(nombre)
                .filter(marca -> marca.getDeletedAt() == null)
                .filter(marca -> idActual == null || !marca.getId().equals(idActual))
                .ifPresent(marca -> {
                    throw new IllegalArgumentException("Ya existe una marca con nombre: " + nombre);
                });
    }

    private void validarSlugUnico(String slug, Integer idActual) {
        String slugNormalizado = normalizarTextoOpcional(slug);
        if (slugNormalizado == null) {
            return;
        }
        marcaRepository.findBySlug(slugNormalizado)
                .filter(marca -> marca.getDeletedAt() == null)
                .filter(marca -> idActual == null || !marca.getId().equals(idActual))
                .ifPresent(marca -> {
                    throw new IllegalArgumentException("Ya existe una marca con slug: " + slugNormalizado);
                });
    }

    private String normalizarTextoOpcional(String valor) {
        if (valor == null || valor.isBlank()) {
            return null;
        }
        return valor.trim();
    }

    private MarcaResponseDto toResponseDto(Marca marca) {
        return new MarcaResponseDto(
                marca.getId(),
                marca.getNombre(),
                marca.getDescripcion(),
                marca.getSlug(),
                marca.getImagen(),
                marca.getPublicadoWeb(),
                marca.getCreatedAt(),
                marca.getUpdatedAt()
        );
    }
}
