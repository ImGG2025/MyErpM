package com.gustavo.backend.modules.catalog.producto.service;

import com.gustavo.backend.common.money.MoneyUtils;
import com.gustavo.backend.exceptions.ResourceNotFoundException;
import com.gustavo.backend.modules.catalog.categoria.model.Categoria;
import com.gustavo.backend.modules.catalog.categoria.repository.CategoriaRepository;
import com.gustavo.backend.modules.catalog.marca.model.Marca;
import com.gustavo.backend.modules.catalog.marca.repository.MarcaRepository;
import com.gustavo.backend.modules.catalog.producto.dto.ProductoRequestDto;
import com.gustavo.backend.modules.catalog.producto.dto.ProductoResponseDto;
import com.gustavo.backend.modules.catalog.producto.model.Producto;
import com.gustavo.backend.modules.catalog.producto.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final MarcaRepository marcaRepository;

    public ProductoServiceImpl(
            ProductoRepository productoRepository,
            CategoriaRepository categoriaRepository,
            MarcaRepository marcaRepository
    ) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
        this.marcaRepository = marcaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponseDto> listarProductos(Boolean publicadoWeb, Integer categoriaId, Integer marcaId) {
        if (Boolean.TRUE.equals(publicadoWeb)) {
            return productoRepository.findByPublicadoWebTrueAndDeletedAtIsNull()
                    .stream()
                    .map(this::toResponseDto)
                    .toList();
        }
        if (categoriaId != null) {
            return productoRepository.findByCategoriaIdAndDeletedAtIsNull(categoriaId)
                    .stream()
                    .map(this::toResponseDto)
                    .toList();
        }
        if (marcaId != null) {
            return productoRepository.findByMarcaIdAndDeletedAtIsNull(marcaId)
                    .stream()
                    .map(this::toResponseDto)
                    .toList();
        }
        return productoRepository.findByDeletedAtIsNull()
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoResponseDto obtenerPorId(Integer id) {
        return toResponseDto(buscarProducto(id));
    }

    @Override
    @Transactional
    public ProductoResponseDto crearProducto(ProductoRequestDto requestDto) {
        validarSkuUnico(requestDto.sku(), null);
        validarSlugUnico(requestDto.slug(), null);

        Producto producto = new Producto();
        aplicarDatos(producto, requestDto);
        return toResponseDto(productoRepository.save(producto));
    }

    @Override
    @Transactional
    public ProductoResponseDto actualizarProducto(Integer id, ProductoRequestDto requestDto) {
        Producto producto = buscarProducto(id);
        validarSkuUnico(requestDto.sku(), id);
        validarSlugUnico(requestDto.slug(), id);

        aplicarDatos(producto, requestDto);
        return toResponseDto(productoRepository.save(producto));
    }

    @Override
    @Transactional
    public void eliminarProducto(Integer id) {
        Producto producto = buscarProducto(id);
        producto.setDeletedAt(LocalDateTime.now());
        productoRepository.save(producto);
    }

    private Producto buscarProducto(Integer id) {
        return productoRepository.findById(id)
                .filter(producto -> producto.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Producto con id " + id + " no se encuentra"));
    }

    private Categoria buscarCategoria(Integer id) {
        return categoriaRepository.findById(id)
                .filter(categoria -> categoria.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria con id " + id + " no se encuentra"));
    }

    private Marca buscarMarca(Integer id) {
        return marcaRepository.findById(id)
                .filter(marca -> marca.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Marca con id " + id + " no se encuentra"));
    }

    private void aplicarDatos(Producto producto, ProductoRequestDto requestDto) {
        producto.setSku(requestDto.sku());
        producto.setNombre(requestDto.nombre());
        producto.setDescripcion(requestDto.descripcion());
        producto.setPrecioCompra(requestDto.precioCompra());
        producto.setPrecioLista(requestDto.precioLista());
        producto.setPrecioVenta(requestDto.precioVenta());
        producto.setPrecioMinimo(requestDto.precioMinimo());
        producto.setCategoria(buscarCategoria(requestDto.categoriaId()));
        producto.setMarca(buscarMarca(requestDto.marcaId()));
        producto.setRequiereSerie(requestDto.requiereSerie() == null || requestDto.requiereSerie());
        producto.setSlug(normalizarTextoOpcional(requestDto.slug()));
        producto.setPublicadoWeb(Boolean.TRUE.equals(requestDto.publicadoWeb()));
        producto.setCaracteristicas(normalizarTextoOpcional(requestDto.caracteristicas()));
        producto.setEspecificaciones(normalizarTextoOpcional(requestDto.especificaciones()));
        producto.setImagenes(normalizarTextoOpcional(requestDto.imagenes()));
        producto.setPrecioOferta(requestDto.precioOferta());
        producto.setStockBase(requestDto.stockBase() == null ? 0 : requestDto.stockBase());
        producto.setCalificacionPromedio(requestDto.calificacionPromedio() == null ? BigDecimal.ZERO : requestDto.calificacionPromedio());
        producto.setConteoResenas(requestDto.conteoResenas() == null ? 0 : requestDto.conteoResenas());
        producto.setTipoInventario(valorPorDefecto(requestDto.tipoInventario(), "simple"));
        producto.setTieneVariantes(Boolean.TRUE.equals(requestDto.tieneVariantes()));
        producto.setEsDestacado(Boolean.TRUE.equals(requestDto.esDestacado()));
        producto.setInfoGarantia(requestDto.infoGarantia());
    }

    private void validarSkuUnico(String sku, Integer idActual) {
        productoRepository.findBySku(sku)
                .filter(producto -> producto.getDeletedAt() == null)
                .filter(producto -> idActual == null || !producto.getId().equals(idActual))
                .ifPresent(producto -> {
                    throw new IllegalArgumentException("Ya existe un producto con SKU: " + sku);
                });
    }

    private void validarSlugUnico(String slug, Integer idActual) {
        String slugNormalizado = normalizarTextoOpcional(slug);
        if (slugNormalizado == null) {
            return;
        }
        productoRepository.findBySlug(slugNormalizado)
                .filter(producto -> producto.getDeletedAt() == null)
                .filter(producto -> idActual == null || !producto.getId().equals(idActual))
                .ifPresent(producto -> {
                    throw new IllegalArgumentException("Ya existe un producto con slug: " + slugNormalizado);
                });
    }

    private String normalizarTextoOpcional(String valor) {
        if (valor == null || valor.isBlank()) {
            return null;
        }
        return valor.trim();
    }

    private String valorPorDefecto(String valor, String valorPorDefecto) {
        if (valor == null || valor.isBlank()) {
            return valorPorDefecto;
        }
        return valor.trim();
    }

    private ProductoResponseDto toResponseDto(Producto producto) {
        return new ProductoResponseDto(
                producto.getId(),
                producto.getSku(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecioCompra(),
                MoneyUtils.centimosAString(producto.getPrecioCompra()),
                producto.getPrecioLista(),
                MoneyUtils.centimosAString(producto.getPrecioLista()),
                producto.getPrecioVenta(),
                MoneyUtils.centimosAString(producto.getPrecioVenta()),
                producto.getPrecioMinimo(),
                MoneyUtils.centimosAString(producto.getPrecioMinimo()),
                producto.getCategoria().getId(),
                producto.getCategoria().getNombre(),
                producto.getMarca().getId(),
                producto.getMarca().getNombre(),
                producto.getRequiereSerie(),
                producto.getSlug(),
                producto.getPublicadoWeb(),
                producto.getCaracteristicas(),
                producto.getEspecificaciones(),
                producto.getImagenes(),
                producto.getPrecioOferta(),
                MoneyUtils.centimosAString(producto.getPrecioOferta()),
                producto.getStockBase(),
                producto.getCalificacionPromedio(),
                producto.getConteoResenas(),
                producto.getTipoInventario(),
                producto.getTieneVariantes(),
                producto.getEsDestacado(),
                producto.getInfoGarantia(),
                producto.getCreatedAt(),
                producto.getUpdatedAt()
        );
    }
}
