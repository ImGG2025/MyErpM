package com.gustavo.backend.modules.purchases.service;

import com.gustavo.backend.common.enums.CondicionSerie;
import com.gustavo.backend.common.enums.EstadoMovimientoInventario;
import com.gustavo.backend.common.enums.EstadoUnidadProducto;
import com.gustavo.backend.common.enums.TipoMovimientoInventario;
import com.gustavo.backend.common.money.MoneyUtils;
import com.gustavo.backend.exceptions.ResourceNotFoundException;
import com.gustavo.backend.modules.catalog.producto.model.Producto;
import com.gustavo.backend.modules.catalog.producto.repository.ProductoRepository;
import com.gustavo.backend.modules.identity.usuario.model.Usuario;
import com.gustavo.backend.modules.identity.usuario.repository.UsuarioRepository;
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
import com.gustavo.backend.modules.purchases.dto.CompraDetalleRequestDto;
import com.gustavo.backend.modules.purchases.dto.CompraDetalleResponseDto;
import com.gustavo.backend.modules.purchases.dto.CompraRequestDto;
import com.gustavo.backend.modules.purchases.dto.CompraResponseDto;
import com.gustavo.backend.modules.purchases.dto.ProveedorRequestDto;
import com.gustavo.backend.modules.purchases.dto.ProveedorResponseDto;
import com.gustavo.backend.modules.purchases.model.OrdenCompra;
import com.gustavo.backend.modules.purchases.model.OrdenCompraDetalle;
import com.gustavo.backend.modules.purchases.model.SocioComercial;
import com.gustavo.backend.modules.purchases.repository.OrdenCompraDetalleRepository;
import com.gustavo.backend.modules.purchases.repository.OrdenCompraRepository;
import com.gustavo.backend.modules.purchases.repository.SocioComercialRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PurchaseServiceImpl implements PurchaseService {
    private final SocioComercialRepository socioComercialRepository;
    private final OrdenCompraRepository ordenCompraRepository;
    private final OrdenCompraDetalleRepository ordenCompraDetalleRepository;
    private final ProductoRepository productoRepository;
    private final SedeRepository sedeRepository;
    private final UsuarioRepository usuarioRepository;
    private final StockSedeRepository stockSedeRepository;
    private final LoteInventarioRepository loteInventarioRepository;
    private final UnidadProductoRepository unidadProductoRepository;
    private final MovimientoInventarioRepository movimientoInventarioRepository;

    public PurchaseServiceImpl(
            SocioComercialRepository socioComercialRepository,
            OrdenCompraRepository ordenCompraRepository,
            OrdenCompraDetalleRepository ordenCompraDetalleRepository,
            ProductoRepository productoRepository,
            SedeRepository sedeRepository,
            UsuarioRepository usuarioRepository,
            StockSedeRepository stockSedeRepository,
            LoteInventarioRepository loteInventarioRepository,
            UnidadProductoRepository unidadProductoRepository,
            MovimientoInventarioRepository movimientoInventarioRepository
    ) {
        this.socioComercialRepository = socioComercialRepository;
        this.ordenCompraRepository = ordenCompraRepository;
        this.ordenCompraDetalleRepository = ordenCompraDetalleRepository;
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
    public List<ProveedorResponseDto> listarProveedores() {
        return socioComercialRepository.findByTipo("PROVEEDOR").stream().map(this::toProveedorDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProveedorResponseDto obtenerProveedor(Integer id) {
        return toProveedorDto(buscarProveedor(id));
    }

    @Override
    @Transactional
    public ProveedorResponseDto crearProveedor(ProveedorRequestDto requestDto) {
        validarDocumentoUnico(requestDto.documento(), null);
        SocioComercial proveedor = new SocioComercial();
        aplicarProveedor(proveedor, requestDto);
        return toProveedorDto(socioComercialRepository.save(proveedor));
    }

    @Override
    @Transactional
    public ProveedorResponseDto actualizarProveedor(Integer id, ProveedorRequestDto requestDto) {
        SocioComercial proveedor = buscarProveedor(id);
        validarDocumentoUnico(requestDto.documento(), id);
        aplicarProveedor(proveedor, requestDto);
        return toProveedorDto(socioComercialRepository.save(proveedor));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompraResponseDto> listarCompras(Integer sedeId, Integer proveedorId, Integer usuarioId) {
        if (sedeId != null) {
            return ordenCompraRepository.findBySedeId(sedeId).stream().map(this::toCompraDto).toList();
        }
        if (proveedorId != null) {
            return ordenCompraRepository.findByProveedorId(proveedorId).stream().map(this::toCompraDto).toList();
        }
        if (usuarioId != null) {
            return ordenCompraRepository.findByUsuarioId(usuarioId).stream().map(this::toCompraDto).toList();
        }
        return ordenCompraRepository.findAll().stream().map(this::toCompraDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CompraResponseDto obtenerCompra(Integer id) {
        return toCompraDto(buscarCompra(id));
    }

    @Override
    @Transactional
    public CompraResponseDto registrarCompra(CompraRequestDto requestDto) {
        OrdenCompra orden = new OrdenCompra();
        orden.setNumeroGuia(requestDto.numeroGuia());
        orden.setTipoDocumento(valorPorDefecto(requestDto.tipoDocumento(), "FACTURA"));
        orden.setNumeroDocumento(requestDto.numeroDocumento());
        orden.setOperacion(valorPorDefecto(requestDto.operacion(), "COMPRA"));
        orden.setProveedor(buscarProveedor(requestDto.proveedorId()));
        orden.setSede(buscarSede(requestDto.sedeId()));
        orden.setUsuario(buscarUsuario(requestDto.usuarioId()));
        orden.setFechaEmision(requestDto.fechaEmision());
        orden.setFechaRecepcion(requestDto.fechaRecepcion() == null ? LocalDateTime.now() : requestDto.fechaRecepcion());
        orden.setEstado(valorPorDefecto(requestDto.estado(), "RECIBIDO"));
        orden.setObservaciones(requestDto.observaciones());
        orden.setTotalCosto(requestDto.totalCosto());
        OrdenCompra guardada = ordenCompraRepository.save(orden);

        for (CompraDetalleRequestDto detalleDto : requestDto.detalles()) {
            registrarDetalleConInventario(guardada, detalleDto);
        }

        return toCompraDto(buscarCompra(guardada.getId()));
    }

    @Override
    @Transactional
    public CompraResponseDto actualizarEstado(Integer id, String estado) {
        OrdenCompra compra = buscarCompra(id);
        compra.setEstado(valorPorDefecto(estado, compra.getEstado()));
        return toCompraDto(ordenCompraRepository.save(compra));
    }

    private void registrarDetalleConInventario(OrdenCompra orden, CompraDetalleRequestDto detalleDto) {
        Producto producto = buscarProducto(detalleDto.productoId());
        Integer cantidadRecibida = detalleDto.cantidadRecibida();

        if (Boolean.TRUE.equals(producto.getRequiereSerie())) {
            int series = detalleDto.seriesList() == null ? 0 : detalleDto.seriesList().size();
            if (series != cantidadRecibida) {
                throw new IllegalArgumentException("El producto " + producto.getSku() + " requiere " + cantidadRecibida + " series");
            }
        }

        OrdenCompraDetalle detalle = new OrdenCompraDetalle();
        detalle.setOrdenCompra(orden);
        detalle.setProducto(producto);
        detalle.setCantidadPedida(detalleDto.cantidadPedida());
        detalle.setCantidadRecibida(cantidadRecibida);
        detalle.setCostoUnitario(detalleDto.costoUnitario());
        detalle.setTieneGarantia(Boolean.TRUE.equals(detalleDto.tieneGarantia()));
        detalle.setDocumentoGarantia(detalleDto.documentoGarantia());
        detalle.setGarantiaDias(detalleDto.garantiaDias());
        if (detalleDto.garantiaDias() != null) {
            detalle.setFechaVencGarantia(orden.getFechaRecepcion().plusDays(detalleDto.garantiaDias()));
        }
        OrdenCompraDetalle detalleGuardado = ordenCompraDetalleRepository.save(detalle);

        LoteInventario lote = new LoteInventario();
        lote.setProducto(producto);
        lote.setSede(orden.getSede());
        lote.setOrdenCompraDetalleId(detalleGuardado.getId());
        lote.setCantidadOriginal(cantidadRecibida);
        lote.setCantidadDisponible(cantidadRecibida);
        lote.setCostoUnitario(detalleDto.costoUnitario());
        LoteInventario loteGuardado = loteInventarioRepository.save(lote);

        StockSede stock = stockSedeRepository.findByProductoIdAndSedeId(producto.getId(), orden.getSede().getId())
                .orElseGet(StockSede::new);
        stock.setProducto(producto);
        stock.setSede(orden.getSede());
        stock.setCantidad((stock.getCantidad() == null ? 0 : stock.getCantidad()) + cantidadRecibida);
        stockSedeRepository.save(stock);

        if (Boolean.TRUE.equals(producto.getRequiereSerie())) {
            for (String numeroSerie : detalleDto.seriesList()) {
                crearUnidadProducto(orden, producto, detalleGuardado, loteGuardado, numeroSerie, detalleDto);
            }
        }

        MovimientoInventario movimiento = new MovimientoInventario();
        movimiento.setProducto(producto);
        movimiento.setSede(orden.getSede());
        movimiento.setCantidad(cantidadRecibida);
        movimiento.setTipo(TipoMovimientoInventario.COMPRA_INGRESO);
        movimiento.setMotivo("Ingreso por compra " + orden.getNumeroDocumento());
        movimiento.setReferenciaId(String.valueOf(orden.getId()));
        movimiento.setEstado(EstadoMovimientoInventario.REGISTRADO);
        movimiento.setUsuario(orden.getUsuario());
        movimientoInventarioRepository.save(movimiento);
    }

    private void crearUnidadProducto(
            OrdenCompra orden,
            Producto producto,
            OrdenCompraDetalle detalle,
            LoteInventario lote,
            String numeroSerie,
            CompraDetalleRequestDto detalleDto
    ) {
        unidadProductoRepository.findByNumeroSerie(numeroSerie)
                .ifPresent(unidad -> {
                    throw new IllegalArgumentException("Ya existe una unidad con numero de serie: " + numeroSerie);
                });
        UnidadProducto unidad = new UnidadProducto();
        unidad.setProducto(producto);
        unidad.setSede(orden.getSede());
        unidad.setNumeroSerie(numeroSerie);
        unidad.setEstado(EstadoUnidadProducto.DISPONIBLE);
        unidad.setCondicion(CondicionSerie.NUEVO);
        unidad.setUbicacionActual("Ingreso compra " + orden.getNumeroDocumento());
        unidad.setOrdenCompraDetalleId(detalle.getId());
        unidad.setLote(lote);
        if (Boolean.TRUE.equals(detalleDto.tieneGarantia())) {
            unidad.setFechaGarantiaInicio(orden.getFechaRecepcion());
            unidad.setFechaGarantiaFin(detalle.getFechaVencGarantia());
        }
        unidadProductoRepository.save(unidad);
    }

    private void aplicarProveedor(SocioComercial proveedor, ProveedorRequestDto requestDto) {
        proveedor.setNombre(requestDto.nombre());
        proveedor.setTipo(valorPorDefecto(requestDto.tipo(), "PROVEEDOR"));
        proveedor.setDocumento(normalizarTextoOpcional(requestDto.documento()));
        proveedor.setTelefono(requestDto.telefono());
        proveedor.setEmail(requestDto.email());
        proveedor.setDireccion(requestDto.direccion());
    }

    private void validarDocumentoUnico(String documento, Integer idActual) {
        String documentoNormalizado = normalizarTextoOpcional(documento);
        if (documentoNormalizado == null) {
            return;
        }
        socioComercialRepository.findByDocumento(documentoNormalizado)
                .filter(proveedor -> idActual == null || !proveedor.getId().equals(idActual))
                .ifPresent(proveedor -> {
                    throw new IllegalArgumentException("Ya existe un socio comercial con documento: " + documentoNormalizado);
                });
    }

    private SocioComercial buscarProveedor(Integer id) {
        return socioComercialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor con id " + id + " no se encuentra"));
    }

    private OrdenCompra buscarCompra(Integer id) {
        return ordenCompraRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Compra con id " + id + " no se encuentra"));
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

    private ProveedorResponseDto toProveedorDto(SocioComercial proveedor) {
        return new ProveedorResponseDto(
                proveedor.getId(),
                proveedor.getNombre(),
                proveedor.getTipo(),
                proveedor.getDocumento(),
                proveedor.getTelefono(),
                proveedor.getEmail(),
                proveedor.getDireccion(),
                proveedor.getCreatedAt(),
                proveedor.getUpdatedAt()
        );
    }

    private CompraResponseDto toCompraDto(OrdenCompra compra) {
        return new CompraResponseDto(
                compra.getId(),
                compra.getNumeroGuia(),
                compra.getTipoDocumento(),
                compra.getNumeroDocumento(),
                compra.getOperacion(),
                compra.getProveedor().getId(),
                compra.getProveedor().getNombre(),
                compra.getSede().getId(),
                compra.getSede().getNombre(),
                compra.getUsuario().getId(),
                compra.getUsuario().getUsername(),
                compra.getFechaEmision(),
                compra.getFechaRecepcion(),
                compra.getEstado(),
                compra.getObservaciones(),
                compra.getTotalCosto(),
                MoneyUtils.centimosAString(compra.getTotalCosto()),
                ordenCompraDetalleRepository.findByOrdenCompraId(compra.getId()).stream().map(this::toDetalleDto).toList(),
                compra.getCreatedAt(),
                compra.getUpdatedAt()
        );
    }

    private CompraDetalleResponseDto toDetalleDto(OrdenCompraDetalle detalle) {
        return new CompraDetalleResponseDto(
                detalle.getId(),
                detalle.getProducto().getId(),
                detalle.getProducto().getNombre(),
                detalle.getCantidadPedida(),
                detalle.getCantidadRecibida(),
                detalle.getCostoUnitario(),
                MoneyUtils.centimosAString(detalle.getCostoUnitario()),
                detalle.getTieneGarantia(),
                detalle.getDocumentoGarantia(),
                detalle.getGarantiaDias(),
                detalle.getFechaVencGarantia()
        );
    }
}
