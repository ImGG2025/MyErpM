package com.gustavo.backend.modules.catalog.categoria.service;

import com.gustavo.backend.exceptions.ResourceNotFoundException;
import com.gustavo.backend.modules.catalog.categoria.dto.CategoriaRequestDto;
import com.gustavo.backend.modules.catalog.categoria.dto.CategoriaResponseDto;
import com.gustavo.backend.modules.catalog.categoria.model.Categoria;
import com.gustavo.backend.modules.catalog.categoria.repository.CategoriaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CategoriaServiceImpl implements CategoriaService {
    private final CategoriaRepository categoriaRepository;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoriaResponseDto> listarCategorias(Boolean publicadoWeb) {
        if (Boolean.TRUE.equals(publicadoWeb)) {
            return categoriaRepository.findByPublicadoWebTrueAndDeletedAtIsNull()
                    .stream()
                    .map(this::toResponseDto)
                    .toList();
        }
        return categoriaRepository.findByDeletedAtIsNull()
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CategoriaResponseDto obtenerPorId(Integer id) {
        return toResponseDto(buscarCategoria(id));
    }

    @Override
    @Transactional
    public CategoriaResponseDto crearCategoria(CategoriaRequestDto requestDto) {
        validarNombreUnico(requestDto.nombre(), null);
        validarSlugUnico(requestDto.slug(), null);

        Categoria categoria = new Categoria();
        aplicarDatos(categoria, requestDto);
        return toResponseDto(categoriaRepository.save(categoria));
    }

    @Override
    @Transactional
    public CategoriaResponseDto actualizarCategoria(Integer id, CategoriaRequestDto requestDto) {
        Categoria categoria = buscarCategoria(id);
        validarNombreUnico(requestDto.nombre(), id);
        validarSlugUnico(requestDto.slug(), id);

        aplicarDatos(categoria, requestDto);
        return toResponseDto(categoriaRepository.save(categoria));
    }

    @Override
    @Transactional
    public void eliminarCategoria(Integer id) {
        Categoria categoria = buscarCategoria(id);
        categoria.setDeletedAt(LocalDateTime.now());
        categoriaRepository.save(categoria);
    }

    private Categoria buscarCategoria(Integer id) {
        return categoriaRepository.findById(id)
                .filter(categoria -> categoria.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria con id " + id + " no se encuentra"));
    }

    private void aplicarDatos(Categoria categoria, CategoriaRequestDto requestDto) {
        categoria.setNombre(requestDto.nombre());
        categoria.setDescripcion(requestDto.descripcion());
        categoria.setSlug(normalizarTextoOpcional(requestDto.slug()));
        categoria.setImagen(requestDto.imagen());
        categoria.setIcono(requestDto.icono());
        categoria.setBannerTitulo(requestDto.bannerTitulo());
        categoria.setBannerDesc(requestDto.bannerDesc());
        categoria.setPublicadoWeb(requestDto.publicadoWeb() == null || requestDto.publicadoWeb());
    }

    private void validarNombreUnico(String nombre, Integer idActual) {
        categoriaRepository.findByNombre(nombre)
                .filter(categoria -> categoria.getDeletedAt() == null)
                .filter(categoria -> idActual == null || !categoria.getId().equals(idActual))
                .ifPresent(categoria -> {
                    throw new IllegalArgumentException("Ya existe una categoria con nombre: " + nombre);
                });
    }

    private void validarSlugUnico(String slug, Integer idActual) {
        String slugNormalizado = normalizarTextoOpcional(slug);
        if (slugNormalizado == null) {
            return;
        }
        categoriaRepository.findBySlug(slugNormalizado)
                .filter(categoria -> categoria.getDeletedAt() == null)
                .filter(categoria -> idActual == null || !categoria.getId().equals(idActual))
                .ifPresent(categoria -> {
                    throw new IllegalArgumentException("Ya existe una categoria con slug: " + slugNormalizado);
                });
    }

    private String normalizarTextoOpcional(String valor) {
        if (valor == null || valor.isBlank()) {
            return null;
        }
        return valor.trim();
    }

    private CategoriaResponseDto toResponseDto(Categoria categoria) {
        return new CategoriaResponseDto(
                categoria.getId(),
                categoria.getNombre(),
                categoria.getDescripcion(),
                categoria.getSlug(),
                categoria.getImagen(),
                categoria.getIcono(),
                categoria.getBannerTitulo(),
                categoria.getBannerDesc(),
                categoria.getPublicadoWeb(),
                categoria.getCreatedAt(),
                categoria.getUpdatedAt()
        );
    }
}
