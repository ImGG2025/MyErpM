package com.gustavo.backend.modules.inventory.service;

import com.gustavo.backend.common.enums.CondicionSerie;
import com.gustavo.backend.common.enums.EstadoMovimientoInventario;
import com.gustavo.backend.common.enums.EstadoUnidadProducto;
import com.gustavo.backend.common.money.MoneyUtils;
import com.gustavo.backend.exceptions.ResourceNotFoundException;
import com.gustavo.backend.modules.catalog.producto.model.Producto;
import com.gustavo.backend.modules.catalog.producto.repository.ProductoRepository;
import com.gustavo.backend.modules.identity.usuario.model.Usuario;
import com.gustavo.backend.modules.identity.usuario.repository.UsuarioRepository;
import com.gustavo.backend.modules.inventory.dto.LoteInventarioRequestDto;
import com.gustavo.backend.modules.inventory.dto.LoteInventarioResponseDto;
import com.gustavo.backend.modules.inventory.dto.MovimientoInventarioRequestDto;
import com.gustavo.backend.modules.inventory.dto.MovimientoInventarioResponseDto;
import com.gustavo.backend.modules.inventory.dto.StockSedeRequestDto;
import com.gustavo.backend.modules.inventory.dto.StockSedeResponseDto;
import com.gustavo.backend.modules.inventory.dto.UnidadProductoRequestDto;
import com.gustavo.backend.modules.inventory.dto.UnidadProductoResponseDto;
import com.gustavo.backend.modules.inventory.model.LoteInventario;
import com.gustavo.backend.modules.inventory.model.MovimientoInventario;
import com.gustavo.backend.modules.inventory.model.StockSede;
import com.gustavo.backend.modules.inventory.model.UnidadProducto;
import com.gustavo.backend.modules.inventory.repository.LoteInventarioRepository;
import com.gustavo.backend.modules.inventory.repository.MovimientoInventarioRepository;
import com.gustavo.backend.modules.inventory.repository.StockSedeRepository;
import com.gustavo.backend.modules.inventory.repository.UnidadProductoRepository;
import com.gustavo.backend.modules.organization.sede.model.Sede;
import com.gustavo.backend.modules.organization.sede.repository.SedeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InventoryServiceImpl implements InventoryService {
    private final ProductoRepository productoRepository;
    private final SedeRepository sedeRepository;
    private final UsuarioRepository usuarioRepository;
    private final StockSedeRepository stockSedeRepository;
    private final LoteInventarioRepository loteInventarioRepository;
    private final UnidadProductoRepository unidadProductoRepository;
    private final MovimientoInventarioRepository movimientoInventarioRepository;

    public InventoryServiceImpl(
            ProductoRepository productoRepository,
            SedeRepository sedeRepository,
            UsuarioRepository usuarioRepository,
            StockSedeRepository stockSedeRepository,
            LoteInventarioRepository loteInventarioRepository,
            UnidadProductoRepository unidadProductoRepository,
            MovimientoInventarioRepository movimientoInventarioRepository
    ) {
        this.productoRepository = productoRepository;
        this.sedeRepository = sedeRepository;
        this.usuarioRepository = usuarioRepository;
        this.stockSedeRepository = stockSedeRepository;
        this.loteInventarioRepository = loteInventarioRepository;
        this.unidadProductoRepository = unidadProductoRepository;
        this.movimientoInventarioRepository = movimientoInventarioRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<StockSedeResponseDto> listarStock(Integer productoId, Integer sedeId) {
        if (productoId != null && sedeId != null) {
            return stockSedeRepository.findByProductoIdAndSedeId(productoId, sedeId)
                    .stream().map(this::toStockDto).toList();
        }
        if (productoId != null) {
            return stockSedeRepository.findByProductoId(productoId).stream().map(this::toStockDto).toList();
        }
        if (sedeId != null) {
            return stockSedeRepository.findBySedeId(sedeId).stream().map(this::toStockDto).toList();
        }
        return stockSedeRepository.findAll().stream().map(this::toStockDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public StockSedeResponseDto obtenerStock(Integer id) {
        return toStockDto(buscarStock(id));
    }

    @Override
    @Transactional
    public StockSedeResponseDto guardarStock(StockSedeRequestDto requestDto) {
        StockSede stock = stockSedeRepository.findByProductoIdAndSedeId(requestDto.productoId(), requestDto.sedeId())
                .orElseGet(StockSede::new);
        stock.setProducto(buscarProducto(requestDto.productoId()));
        stock.setSede(buscarSede(requestDto.sedeId()));
        stock.setCantidad(requestDto.cantidad());
        return toStockDto(stockSedeRepository.save(stock));
    }

    @Override
    @Transactional
    public void eliminarStock(Integer id) {
        stockSedeRepository.delete(buscarStock(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<LoteInventarioResponseDto> listarLotes(Integer productoId, Integer sedeId, Boolean soloDisponibles) {
        if (productoId != null && sedeId != null && Boolean.TRUE.equals(soloDisponibles)) {
            return loteInventarioRepository
                    .findByProductoIdAndSedeIdAndCantidadDisponibleGreaterThanOrderByFechaIngresoAsc(productoId, sedeId, 0)
                    .stream().map(this::toLoteDto).toList();
        }
        if (productoId != null && sedeId != null) {
            return loteInventarioRepository.findByProductoIdAndSedeId(productoId, sedeId)
                    .stream().map(this::toLoteDto).toList();
        }
        return loteInventarioRepository.findAll().stream().map(this::toLoteDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public LoteInventarioResponseDto obtenerLote(Integer id) {
        return toLoteDto(buscarLote(id));
    }

    @Override
    @Transactional
    public LoteInventarioResponseDto crearLote(LoteInventarioRequestDto requestDto) {
        LoteInventario lote = new LoteInventario();
        aplicarLote(lote, requestDto);
        return toLoteDto(loteInventarioRepository.save(lote));
    }

    @Override
    @Transactional
    public LoteInventarioResponseDto actualizarLote(Integer id, LoteInventarioRequestDto requestDto) {
        LoteInventario lote = buscarLote(id);
        aplicarLote(lote, requestDto);
        return toLoteDto(loteInventarioRepository.save(lote));
    }

    @Override
    @Transactional
    public void eliminarLote(Integer id) {
        loteInventarioRepository.delete(buscarLote(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UnidadProductoResponseDto> listarUnidades(Integer productoId, Integer sedeId, EstadoUnidadProducto estado) {
        if (productoId != null) {
            return unidadProductoRepository.findByProductoId(productoId).stream().map(this::toUnidadDto).toList();
        }
        if (sedeId != null) {
            return unidadProductoRepository.findBySedeId(sedeId).stream().map(this::toUnidadDto).toList();
        }
        if (estado != null) {
            return unidadProductoRepository.findByEstado(estado).stream().map(this::toUnidadDto).toList();
        }
        return unidadProductoRepository.findAll().stream().map(this::toUnidadDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public UnidadProductoResponseDto obtenerUnidad(Integer id) {
        return toUnidadDto(buscarUnidad(id));
    }

    @Override
    @Transactional
    public UnidadProductoResponseDto crearUnidad(UnidadProductoRequestDto requestDto) {
        unidadProductoRepository.findByNumeroSerie(requestDto.numeroSerie())
                .ifPresent(unidad -> {
                    throw new IllegalArgumentException("Ya existe una unidad con numero de serie: " + requestDto.numeroSerie());
                });
        UnidadProducto unidad = new UnidadProducto();
        aplicarUnidad(unidad, requestDto);
        return toUnidadDto(unidadProductoRepository.save(unidad));
    }

    @Override
    @Transactional
    public UnidadProductoResponseDto actualizarUnidad(Integer id, UnidadProductoRequestDto requestDto) {
        UnidadProducto unidad = buscarUnidad(id);
        unidadProductoRepository.findByNumeroSerie(requestDto.numeroSerie())
                .filter(existente -> !existente.getId().equals(id))
                .ifPresent(existente -> {
                    throw new IllegalArgumentException("Ya existe una unidad con numero de serie: " + requestDto.numeroSerie());
                });
        aplicarUnidad(unidad, requestDto);
        return toUnidadDto(unidadProductoRepository.save(unidad));
    }

    @Override
    @Transactional
    public void eliminarUnidad(Integer id) {
        unidadProductoRepository.delete(buscarUnidad(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovimientoInventarioResponseDto> listarMovimientos(Integer productoId, Integer sedeId, Integer usuarioId) {
        if (productoId != null) {
            return movimientoInventarioRepository.findByProductoId(productoId).stream().map(this::toMovimientoDto).toList();
        }
        if (sedeId != null) {
            return movimientoInventarioRepository.findBySedeId(sedeId).stream().map(this::toMovimientoDto).toList();
        }
        if (usuarioId != null) {
            return movimientoInventarioRepository.findByUsuarioId(usuarioId).stream().map(this::toMovimientoDto).toList();
        }
        return movimientoInventarioRepository.findAll().stream().map(this::toMovimientoDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public MovimientoInventarioResponseDto obtenerMovimiento(Integer id) {
        return toMovimientoDto(buscarMovimiento(id));
    }

    @Override
    @Transactional
    public MovimientoInventarioResponseDto crearMovimiento(MovimientoInventarioRequestDto requestDto) {
        MovimientoInventario movimiento = new MovimientoInventario();
        aplicarMovimiento(movimiento, requestDto);
        return toMovimientoDto(movimientoInventarioRepository.save(movimiento));
    }

    @Override
    @Transactional
    public MovimientoInventarioResponseDto actualizarMovimiento(Integer id, MovimientoInventarioRequestDto requestDto) {
        MovimientoInventario movimiento = buscarMovimiento(id);
        aplicarMovimiento(movimiento, requestDto);
        return toMovimientoDto(movimientoInventarioRepository.save(movimiento));
    }

    @Override
    @Transactional
    public void eliminarMovimiento(Integer id) {
        movimientoInventarioRepository.delete(buscarMovimiento(id));
    }

    private Producto buscarProducto(Integer id) {
        return productoRepository.findById(id)
                .filter(producto -> producto.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Producto con id " + id + " no se encuentra"));
    }

    private Sede buscarSede(Integer id) {
        return sedeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sede con id " + id + " no se encuentra"));
    }

    private Usuario buscarUsuario(Integer id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario con id " + id + " no se encuentra"));
    }

    private StockSede buscarStock(Integer id) {
        return stockSedeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("StockSede con id " + id + " no se encuentra"));
    }

    private LoteInventario buscarLote(Integer id) {
        return loteInventarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("LoteInventario con id " + id + " no se encuentra"));
    }

    private UnidadProducto buscarUnidad(Integer id) {
        return unidadProductoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("UnidadProducto con id " + id + " no se encuentra"));
    }

    private MovimientoInventario buscarMovimiento(Integer id) {
        return movimientoInventarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MovimientoInventario con id " + id + " no se encuentra"));
    }

    private void aplicarLote(LoteInventario lote, LoteInventarioRequestDto requestDto) {
        lote.setProducto(buscarProducto(requestDto.productoId()));
        lote.setSede(buscarSede(requestDto.sedeId()));
        lote.setOrdenCompraDetalleId(requestDto.ordenCompraDetalleId());
        lote.setCantidadOriginal(requestDto.cantidadOriginal());
        lote.setCantidadDisponible(requestDto.cantidadDisponible());
        lote.setCostoUnitario(requestDto.costoUnitario());
    }

    private void aplicarUnidad(UnidadProducto unidad, UnidadProductoRequestDto requestDto) {
        unidad.setProducto(buscarProducto(requestDto.productoId()));
        unidad.setSede(buscarSede(requestDto.sedeId()));
        unidad.setNumeroSerie(requestDto.numeroSerie());
        unidad.setEstado(requestDto.estado() == null ? EstadoUnidadProducto.DISPONIBLE : requestDto.estado());
        unidad.setCondicion(requestDto.condicion() == null ? CondicionSerie.NUEVO : requestDto.condicion());
        unidad.setUbicacionActual(requestDto.ubicacionActual());
        unidad.setVentaDetalleId(requestDto.ventaDetalleId());
        unidad.setPrestamoId(requestDto.prestamoId());
        unidad.setOrdenCompraDetalleId(requestDto.ordenCompraDetalleId());
        unidad.setLote(requestDto.loteId() == null ? null : buscarLote(requestDto.loteId()));
        unidad.setVarianteId(requestDto.varianteId());
        unidad.setFechaGarantiaInicio(requestDto.fechaGarantiaInicio());
        unidad.setFechaGarantiaFin(requestDto.fechaGarantiaFin());
        unidad.setHistorialGarantia(requestDto.historialGarantia());
    }

    private void aplicarMovimiento(MovimientoInventario movimiento, MovimientoInventarioRequestDto requestDto) {
        movimiento.setProducto(buscarProducto(requestDto.productoId()));
        movimiento.setSede(buscarSede(requestDto.sedeId()));
        movimiento.setSedeDestino(requestDto.sedeDestinoId() == null ? null : buscarSede(requestDto.sedeDestinoId()));
        movimiento.setCantidad(requestDto.cantidad());
        movimiento.setTipo(requestDto.tipo());
        movimiento.setMotivo(requestDto.motivo());
        movimiento.setReferenciaId(requestDto.referenciaId());
        movimiento.setEstado(requestDto.estado() == null ? EstadoMovimientoInventario.REGISTRADO : requestDto.estado());
        movimiento.setUsuario(buscarUsuario(requestDto.usuarioId()));
    }

    private StockSedeResponseDto toStockDto(StockSede stock) {
        return new StockSedeResponseDto(
                stock.getId(),
                stock.getProducto().getId(),
                stock.getProducto().getNombre(),
                stock.getSede().getId(),
                stock.getSede().getNombre(),
                stock.getCantidad()
        );
    }

    private LoteInventarioResponseDto toLoteDto(LoteInventario lote) {
        return new LoteInventarioResponseDto(
                lote.getId(),
                lote.getProducto().getId(),
                lote.getProducto().getNombre(),
                lote.getSede().getId(),
                lote.getSede().getNombre(),
                lote.getOrdenCompraDetalleId(),
                lote.getCantidadOriginal(),
                lote.getCantidadDisponible(),
                lote.getCostoUnitario(),
                MoneyUtils.centimosAString(lote.getCostoUnitario()),
                lote.getFechaIngreso()
        );
    }

    private UnidadProductoResponseDto toUnidadDto(UnidadProducto unidad) {
        return new UnidadProductoResponseDto(
                unidad.getId(),
                unidad.getProducto().getId(),
                unidad.getProducto().getNombre(),
                unidad.getSede().getId(),
                unidad.getSede().getNombre(),
                unidad.getNumeroSerie(),
                unidad.getEstado(),
                unidad.getCondicion(),
                unidad.getUbicacionActual(),
                unidad.getVentaDetalleId(),
                unidad.getPrestamoId(),
                unidad.getOrdenCompraDetalleId(),
                unidad.getLote() == null ? null : unidad.getLote().getId(),
                unidad.getVarianteId(),
                unidad.getFechaGarantiaInicio(),
                unidad.getFechaGarantiaFin(),
                unidad.getHistorialGarantia(),
                unidad.getCreatedAt(),
                unidad.getUpdatedAt()
        );
    }

    private MovimientoInventarioResponseDto toMovimientoDto(MovimientoInventario movimiento) {
        return new MovimientoInventarioResponseDto(
                movimiento.getId(),
                movimiento.getProducto().getId(),
                movimiento.getProducto().getNombre(),
                movimiento.getSede().getId(),
                movimiento.getSede().getNombre(),
                movimiento.getSedeDestino() == null ? null : movimiento.getSedeDestino().getId(),
                movimiento.getSedeDestino() == null ? null : movimiento.getSedeDestino().getNombre(),
                movimiento.getCantidad(),
                movimiento.getTipo(),
                movimiento.getMotivo(),
                movimiento.getReferenciaId(),
                movimiento.getEstado(),
                movimiento.getUsuario().getId(),
                movimiento.getUsuario().getUsername(),
                movimiento.getCreatedAt()
        );
    }
}
