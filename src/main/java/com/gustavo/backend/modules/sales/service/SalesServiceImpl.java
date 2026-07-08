package com.gustavo.backend.modules.sales.service;

import com.gustavo.backend.common.enums.EstadoPago;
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
import com.gustavo.backend.modules.sales.dto.ClienteRequestDto;
import com.gustavo.backend.modules.sales.dto.ClienteResponseDto;
import com.gustavo.backend.modules.sales.dto.VentaDetalleRequestDto;
import com.gustavo.backend.modules.sales.dto.VentaDetalleResponseDto;
import com.gustavo.backend.modules.sales.dto.VentaRequestDto;
import com.gustavo.backend.modules.sales.dto.VentaResponseDto;
import com.gustavo.backend.modules.sales.model.Cliente;
import com.gustavo.backend.modules.sales.model.Venta;
import com.gustavo.backend.modules.sales.model.VentaDetalle;
import com.gustavo.backend.modules.sales.model.VentaLote;
import com.gustavo.backend.modules.sales.repository.ClienteRepository;
import com.gustavo.backend.modules.sales.repository.VentaDetalleRepository;
import com.gustavo.backend.modules.sales.repository.VentaLoteRepository;
import com.gustavo.backend.modules.sales.repository.VentaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SalesServiceImpl implements SalesService {
    private final ClienteRepository clienteRepository;
    private final VentaRepository ventaRepository;
    private final VentaDetalleRepository ventaDetalleRepository;
    private final VentaLoteRepository ventaLoteRepository;
    private final ProductoRepository productoRepository;
    private final SedeRepository sedeRepository;
    private final UsuarioRepository usuarioRepository;
    private final LoteInventarioRepository loteInventarioRepository;
    private final StockSedeRepository stockSedeRepository;
    private final UnidadProductoRepository unidadProductoRepository;
    private final MovimientoInventarioRepository movimientoInventarioRepository;

    public SalesServiceImpl(
            ClienteRepository clienteRepository,
            VentaRepository ventaRepository,
            VentaDetalleRepository ventaDetalleRepository,
            VentaLoteRepository ventaLoteRepository,
            ProductoRepository productoRepository,
            SedeRepository sedeRepository,
            UsuarioRepository usuarioRepository,
            LoteInventarioRepository loteInventarioRepository,
            StockSedeRepository stockSedeRepository,
            UnidadProductoRepository unidadProductoRepository,
            MovimientoInventarioRepository movimientoInventarioRepository
    ) {
        this.clienteRepository = clienteRepository;
        this.ventaRepository = ventaRepository;
        this.ventaDetalleRepository = ventaDetalleRepository;
        this.ventaLoteRepository = ventaLoteRepository;
        this.productoRepository = productoRepository;
        this.sedeRepository = sedeRepository;
        this.usuarioRepository = usuarioRepository;
        this.loteInventarioRepository = loteInventarioRepository;
        this.stockSedeRepository = stockSedeRepository;
        this.unidadProductoRepository = unidadProductoRepository;
        this.movimientoInventarioRepository = movimientoInventarioRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClienteResponseDto> listarClientes() {
        return clienteRepository.findAll().stream().map(this::toClienteDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ClienteResponseDto obtenerCliente(Integer id) {
        return toClienteDto(buscarCliente(id));
    }

    @Override
    @Transactional
    public ClienteResponseDto crearCliente(ClienteRequestDto requestDto) {
        validarDocumentoCliente(requestDto.documento(), null);
        Cliente cliente = new Cliente();
        aplicarCliente(cliente, requestDto);
        return toClienteDto(clienteRepository.save(cliente));
    }

    @Override
    @Transactional
    public ClienteResponseDto actualizarCliente(Integer id, ClienteRequestDto requestDto) {
        Cliente cliente = buscarCliente(id);
        validarDocumentoCliente(requestDto.documento(), id);
        aplicarCliente(cliente, requestDto);
        return toClienteDto(clienteRepository.save(cliente));
    }

    @Override
    @Transactional
    public void eliminarCliente(Integer id) {
        clienteRepository.delete(buscarCliente(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VentaResponseDto> listarVentas(Integer sedeId, Integer clienteId, Integer usuarioId) {
        if (sedeId != null) {
            return ventaRepository.findBySedeId(sedeId).stream().map(this::toVentaDto).toList();
        }
        if (clienteId != null) {
            return ventaRepository.findByClienteId(clienteId).stream().map(this::toVentaDto).toList();
        }
        if (usuarioId != null) {
            return ventaRepository.findByUsuarioId(usuarioId).stream().map(this::toVentaDto).toList();
        }
        return ventaRepository.findAll().stream().map(this::toVentaDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public VentaResponseDto obtenerVenta(Integer id) {
        return toVentaDto(buscarVenta(id));
    }

    @Override
    @Transactional
    public VentaResponseDto registrarVenta(VentaRequestDto requestDto) {
        if (requestDto.serie() != null && requestDto.correlativo() != null) {
            ventaRepository.findBySerieAndCorrelativo(requestDto.serie(), requestDto.correlativo())
                    .ifPresent(v -> { throw new IllegalArgumentException("Ya existe una venta con serie/correlativo informado"); });
        }

        Sede sede = buscarSede(requestDto.sedeId());
        Usuario usuario = buscarUsuario(requestDto.usuarioId());
        Usuario vendedor = requestDto.vendedorId() == null ? null : buscarUsuario(requestDto.vendedorId());
        Cliente cliente = requestDto.clienteId() == null ? null : buscarCliente(requestDto.clienteId());
        Long total = calcularTotal(requestDto.detalles());
        Long montoPagado = requestDto.montoPagado();
        Long saldo = Math.max(total - montoPagado, 0);

        Venta venta = new Venta();
        venta.setTipoDocumento(requestDto.tipoDocumento());
        venta.setNumeroGuia(requestDto.numeroGuia());
        venta.setTotal(total);
        venta.setMontoPagado(montoPagado);
        venta.setSaldoPendiente(saldo);
        venta.setEstadoPago(calcularEstadoPago(total, montoPagado));
        venta.setMetodoPago(requestDto.metodoPago());
        venta.setCliente(cliente);
        venta.setClienteNombre(cliente == null ? requestDto.clienteNombre() : cliente.getNombre());
        venta.setClienteDocumento(cliente == null ? requestDto.clienteDocumento() : cliente.getDocumento());
        venta.setSede(sede);
        venta.setUsuario(usuario);
        venta.setVendedor(vendedor);
        venta.setEstado("VIGENTE");
        venta.setSerie(requestDto.serie());
        venta.setCorrelativo(requestDto.correlativo());
        venta.setGravada(requestDto.gravada());
        venta.setIgv(requestDto.igv());
        venta.setDestinoVentaId(requestDto.destinoVentaId());
        venta.setComentarios(requestDto.comentarios());
        Venta guardada = ventaRepository.save(venta);

        for (VentaDetalleRequestDto detalleDto : requestDto.detalles()) {
            registrarDetalleConSalidaInventario(guardada, sede, usuario, detalleDto);
        }
        return toVentaDto(buscarVenta(guardada.getId()));
    }

    @Override
    @Transactional
    public VentaResponseDto anularVenta(Integer id, String motivo) {
        Venta venta = buscarVenta(id);
        if ("ANULADA".equalsIgnoreCase(venta.getEstado())) {
            return toVentaDto(venta);
        }

        List<VentaDetalle> detalles = ventaDetalleRepository.findByVentaId(id);
        for (VentaDetalle detalle : detalles) {
            revertirDetalle(venta, detalle);
        }

        venta.setEstado("ANULADA");
        venta.setMotivoAnulacion(motivo);
        venta.setEstadoPago(EstadoPago.ANULADO);
        return toVentaDto(ventaRepository.save(venta));
    }

    private void registrarDetalleConSalidaInventario(Venta venta, Sede sede, Usuario usuario, VentaDetalleRequestDto detalleDto) {
        Producto producto = buscarProducto(detalleDto.productoId());
        if (Boolean.TRUE.equals(producto.getRequiereSerie())) {
            int series = detalleDto.series() == null ? 0 : detalleDto.series().size();
            if (series != detalleDto.cantidad()) {
                throw new IllegalArgumentException("El producto " + producto.getSku() + " requiere " + detalleDto.cantidad() + " series");
            }
        }

        VentaDetalle detalle = new VentaDetalle();
        detalle.setVenta(venta);
        detalle.setProducto(producto);
        detalle.setCantidad(detalleDto.cantidad());
        detalle.setCantidadDevuelta(0);
        detalle.setPrecioUnitario(detalleDto.precioUnitario());
        detalle.setSubtotal(detalleDto.precioUnitario() * detalleDto.cantidad());
        VentaDetalle detalleGuardado = ventaDetalleRepository.save(detalle);

        descontarStock(producto, sede, detalleDto.cantidad());
        consumirLotes(detalleGuardado, producto, sede, detalleDto.cantidad());
        if (Boolean.TRUE.equals(producto.getRequiereSerie())) {
            marcarSeriesVendidas(detalleGuardado, detalleDto.series());
        }
        registrarMovimientoVenta(producto, sede, usuario, detalleDto.cantidad(), venta);
    }

    private void descontarStock(Producto producto, Sede sede, Integer cantidad) {
        StockSede stock = stockSedeRepository.findByProductoIdAndSedeId(producto.getId(), sede.getId())
                .orElseThrow(() -> new IllegalArgumentException("No hay stock para producto " + producto.getSku() + " en sede " + sede.getNombre()));
        if (stock.getCantidad() < cantidad) {
            throw new IllegalArgumentException("Stock insuficiente para producto " + producto.getSku());
        }
        stock.setCantidad(stock.getCantidad() - cantidad);
        stockSedeRepository.save(stock);
    }

    private void consumirLotes(VentaDetalle detalle, Producto producto, Sede sede, Integer cantidad) {
        int restante = cantidad;
        List<LoteInventario> lotes = loteInventarioRepository
                .findByProductoIdAndSedeIdAndCantidadDisponibleGreaterThanOrderByFechaIngresoAsc(producto.getId(), sede.getId(), 0);
        for (LoteInventario lote : lotes) {
            if (restante == 0) {
                break;
            }
            int consumo = Math.min(restante, lote.getCantidadDisponible());
            lote.setCantidadDisponible(lote.getCantidadDisponible() - consumo);
            loteInventarioRepository.save(lote);

            VentaLote ventaLote = new VentaLote();
            ventaLote.setVentaDetalle(detalle);
            ventaLote.setLote(lote);
            ventaLote.setCantidad(consumo);
            ventaLoteRepository.save(ventaLote);
            restante -= consumo;
        }
        if (restante > 0) {
            throw new IllegalArgumentException("Lotes insuficientes para producto " + producto.getSku());
        }
    }

    private void marcarSeriesVendidas(VentaDetalle detalle, List<String> series) {
        for (String numeroSerie : series) {
            UnidadProducto unidad = unidadProductoRepository.findByNumeroSerie(numeroSerie)
                    .orElseThrow(() -> new ResourceNotFoundException("Serie " + numeroSerie + " no se encuentra"));
            if (unidad.getEstado() != EstadoUnidadProducto.DISPONIBLE) {
                throw new IllegalArgumentException("Serie no disponible: " + numeroSerie);
            }
            unidad.setEstado(EstadoUnidadProducto.VENDIDO);
            unidad.setVentaDetalleId(detalle.getId());
            unidadProductoRepository.save(unidad);
        }
    }

    private void registrarMovimientoVenta(Producto producto, Sede sede, Usuario usuario, Integer cantidad, Venta venta) {
        MovimientoInventario movimiento = new MovimientoInventario();
        movimiento.setProducto(producto);
        movimiento.setSede(sede);
        movimiento.setCantidad(cantidad);
        movimiento.setTipo(TipoMovimientoInventario.VENTA_SALIDA);
        movimiento.setMotivo("Salida por venta " + venta.getId());
        movimiento.setReferenciaId(String.valueOf(venta.getId()));
        movimiento.setEstado(EstadoMovimientoInventario.REGISTRADO);
        movimiento.setUsuario(usuario);
        movimientoInventarioRepository.save(movimiento);
    }

    private void revertirDetalle(Venta venta, VentaDetalle detalle) {
        StockSede stock = stockSedeRepository.findByProductoIdAndSedeId(detalle.getProducto().getId(), venta.getSede().getId())
                .orElseGet(StockSede::new);
        stock.setProducto(detalle.getProducto());
        stock.setSede(venta.getSede());
        stock.setCantidad((stock.getCantidad() == null ? 0 : stock.getCantidad()) + detalle.getCantidad());
        stockSedeRepository.save(stock);

        for (VentaLote ventaLote : ventaLoteRepository.findByVentaDetalleId(detalle.getId())) {
            LoteInventario lote = ventaLote.getLote();
            lote.setCantidadDisponible(lote.getCantidadDisponible() + ventaLote.getCantidad());
            loteInventarioRepository.save(lote);
        }

        for (UnidadProducto unidad : unidadProductoRepository.findByProductoId(detalle.getProducto().getId())) {
            if (detalle.getId().equals(unidad.getVentaDetalleId())) {
                unidad.setEstado(EstadoUnidadProducto.DISPONIBLE);
                unidad.setVentaDetalleId(null);
                unidadProductoRepository.save(unidad);
            }
        }

        MovimientoInventario movimiento = new MovimientoInventario();
        movimiento.setProducto(detalle.getProducto());
        movimiento.setSede(venta.getSede());
        movimiento.setCantidad(detalle.getCantidad());
        movimiento.setTipo(TipoMovimientoInventario.VENTA_ANULACION);
        movimiento.setMotivo("Anulacion venta " + venta.getId());
        movimiento.setReferenciaId(String.valueOf(venta.getId()));
        movimiento.setEstado(EstadoMovimientoInventario.REGISTRADO);
        movimiento.setUsuario(venta.getUsuario());
        movimientoInventarioRepository.save(movimiento);
    }

    private Long calcularTotal(List<VentaDetalleRequestDto> detalles) {
        return detalles.stream().mapToLong(d -> d.precioUnitario() * d.cantidad()).sum();
    }

    private EstadoPago calcularEstadoPago(Long total, Long montoPagado) {
        if (montoPagado == null || montoPagado == 0) {
            return EstadoPago.PENDIENTE;
        }
        if (montoPagado >= total) {
            return EstadoPago.PAGADO;
        }
        return EstadoPago.PARCIAL;
    }

    private void aplicarCliente(Cliente cliente, ClienteRequestDto requestDto) {
        cliente.setNombre(requestDto.nombre());
        cliente.setDocumento(normalizarTextoOpcional(requestDto.documento()));
        cliente.setDireccion(requestDto.direccion());
        cliente.setTelefono(requestDto.telefono());
        cliente.setEmail(requestDto.email());
    }

    private void validarDocumentoCliente(String documento, Integer idActual) {
        String normalizado = normalizarTextoOpcional(documento);
        if (normalizado == null) {
            return;
        }
        clienteRepository.findByDocumento(normalizado)
                .filter(cliente -> idActual == null || !cliente.getId().equals(idActual))
                .ifPresent(cliente -> { throw new IllegalArgumentException("Ya existe un cliente con documento: " + normalizado); });
    }

    private Cliente buscarCliente(Integer id) {
        return clienteRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cliente con id " + id + " no se encuentra"));
    }

    private Venta buscarVenta(Integer id) {
        return ventaRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Venta con id " + id + " no se encuentra"));
    }

    private Producto buscarProducto(Integer id) {
        return productoRepository.findById(id).filter(p -> p.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Producto con id " + id + " no se encuentra"));
    }

    private Sede buscarSede(Integer id) {
        return sedeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Sede con id " + id + " no se encuentra"));
    }

    private Usuario buscarUsuario(Integer id) {
        return usuarioRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Usuario con id " + id + " no se encuentra"));
    }

    private String normalizarTextoOpcional(String valor) {
        if (valor == null || valor.isBlank()) {
            return null;
        }
        return valor.trim();
    }

    private ClienteResponseDto toClienteDto(Cliente cliente) {
        return new ClienteResponseDto(cliente.getId(), cliente.getNombre(), cliente.getDocumento(), cliente.getDireccion(), cliente.getTelefono(), cliente.getEmail(), cliente.getCreatedAt(), cliente.getUpdatedAt());
    }

    private VentaResponseDto toVentaDto(Venta venta) {
        return new VentaResponseDto(
                venta.getId(),
                venta.getTipoDocumento(),
                venta.getNumeroGuia(),
                venta.getTotal(),
                MoneyUtils.centimosAString(venta.getTotal()),
                venta.getMontoPagado(),
                MoneyUtils.centimosAString(venta.getMontoPagado()),
                venta.getSaldoPendiente(),
                MoneyUtils.centimosAString(venta.getSaldoPendiente()),
                venta.getEstadoPago(),
                venta.getMetodoPago(),
                venta.getCliente() == null ? null : venta.getCliente().getId(),
                venta.getClienteNombre(),
                venta.getClienteDocumento(),
                venta.getSede().getId(),
                venta.getSede().getNombre(),
                venta.getUsuario().getId(),
                venta.getUsuario().getUsername(),
                venta.getVendedor() == null ? null : venta.getVendedor().getId(),
                venta.getVendedor() == null ? null : venta.getVendedor().getUsername(),
                venta.getEstado(),
                venta.getMotivoAnulacion(),
                venta.getSerie(),
                venta.getCorrelativo(),
                venta.getGravada(),
                venta.getIgv(),
                venta.getDestinoVentaId(),
                venta.getComentarios(),
                ventaDetalleRepository.findByVentaId(venta.getId()).stream().map(this::toDetalleDto).toList(),
                venta.getCreatedAt()
        );
    }

    private VentaDetalleResponseDto toDetalleDto(VentaDetalle detalle) {
        return new VentaDetalleResponseDto(
                detalle.getId(),
                detalle.getProducto().getId(),
                detalle.getProducto().getNombre(),
                detalle.getCantidad(),
                detalle.getCantidadDevuelta(),
                detalle.getPrecioUnitario(),
                MoneyUtils.centimosAString(detalle.getPrecioUnitario()),
                detalle.getSubtotal(),
                MoneyUtils.centimosAString(detalle.getSubtotal())
        );
    }
}
