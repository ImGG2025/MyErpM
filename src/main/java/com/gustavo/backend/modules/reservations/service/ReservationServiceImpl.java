package com.gustavo.backend.modules.reservations.service;

import com.gustavo.backend.common.enums.EstadoUnidadProducto;
import com.gustavo.backend.common.money.MoneyUtils;
import com.gustavo.backend.exceptions.ResourceNotFoundException;
import com.gustavo.backend.modules.catalog.producto.model.Producto;
import com.gustavo.backend.modules.catalog.producto.repository.ProductoRepository;
import com.gustavo.backend.modules.identity.usuario.model.Usuario;
import com.gustavo.backend.modules.identity.usuario.repository.UsuarioRepository;
import com.gustavo.backend.modules.inventory.model.StockSede;
import com.gustavo.backend.modules.inventory.model.UnidadProducto;
import com.gustavo.backend.modules.inventory.repository.StockSedeRepository;
import com.gustavo.backend.modules.inventory.repository.UnidadProductoRepository;
import com.gustavo.backend.modules.organization.sede.model.Sede;
import com.gustavo.backend.modules.organization.sede.repository.SedeRepository;
import com.gustavo.backend.modules.reservations.dto.ReservaDetalleRequestDto;
import com.gustavo.backend.modules.reservations.dto.ReservaDetalleResponseDto;
import com.gustavo.backend.modules.reservations.dto.ReservaRequestDto;
import com.gustavo.backend.modules.reservations.dto.ReservaResponseDto;
import com.gustavo.backend.modules.reservations.model.Reserva;
import com.gustavo.backend.modules.reservations.model.ReservaDetalle;
import com.gustavo.backend.modules.reservations.repository.ReservaDetalleRepository;
import com.gustavo.backend.modules.reservations.repository.ReservaRepository;
import com.gustavo.backend.modules.sales.dto.VentaDetalleRequestDto;
import com.gustavo.backend.modules.sales.dto.VentaRequestDto;
import com.gustavo.backend.modules.sales.dto.VentaResponseDto;
import com.gustavo.backend.modules.sales.model.Cliente;
import com.gustavo.backend.modules.sales.repository.ClienteRepository;
import com.gustavo.backend.modules.sales.service.SalesService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReservationServiceImpl implements ReservationService {
    private final ReservaRepository reservaRepository;
    private final ReservaDetalleRepository reservaDetalleRepository;
    private final ClienteRepository clienteRepository;
    private final SedeRepository sedeRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProductoRepository productoRepository;
    private final StockSedeRepository stockSedeRepository;
    private final UnidadProductoRepository unidadProductoRepository;
    private final SalesService salesService;

    public ReservationServiceImpl(ReservaRepository reservaRepository,
                                  ReservaDetalleRepository reservaDetalleRepository,
                                  ClienteRepository clienteRepository,
                                  SedeRepository sedeRepository,
                                  UsuarioRepository usuarioRepository,
                                  ProductoRepository productoRepository,
                                  StockSedeRepository stockSedeRepository,
                                  UnidadProductoRepository unidadProductoRepository,
                                  SalesService salesService) {
        this.reservaRepository = reservaRepository;
        this.reservaDetalleRepository = reservaDetalleRepository;
        this.clienteRepository = clienteRepository;
        this.sedeRepository = sedeRepository;
        this.usuarioRepository = usuarioRepository;
        this.productoRepository = productoRepository;
        this.stockSedeRepository = stockSedeRepository;
        this.unidadProductoRepository = unidadProductoRepository;
        this.salesService = salesService;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservaResponseDto> listar(Integer sedeId, Integer clienteId, String estado) {
        List<Reserva> reservas;
        if (sedeId != null) {
            reservas = reservaRepository.findBySedeId(sedeId);
        } else if (clienteId != null) {
            reservas = reservaRepository.findByClienteId(clienteId);
        } else if (estado != null && !estado.isBlank()) {
            reservas = reservaRepository.findByEstado(estado.toUpperCase());
        } else {
            reservas = reservaRepository.findAll();
        }
        return reservas.stream().map(this::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ReservaResponseDto obtener(Integer id) {
        return toResponse(buscarReserva(id));
    }

    @Override
    @Transactional
    public ReservaResponseDto crear(ReservaRequestDto requestDto) {
        Sede sede = sedeRepository.findById(requestDto.sedeId())
                .orElseThrow(() -> new ResourceNotFoundException("Sede no encontrada"));
        Usuario usuario = usuarioRepository.findById(requestDto.usuarioId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
        Cliente cliente = requestDto.clienteId() == null ? null : clienteRepository.findById(requestDto.clienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));

        Reserva reserva = new Reserva();
        reserva.setCodigo(generarCodigo());
        reserva.setCliente(cliente);
        reserva.setClienteNombre(cliente == null ? requestDto.clienteNombre() : cliente.getNombre());
        reserva.setClienteDocumento(cliente == null ? requestDto.clienteDocumento() : cliente.getDocumento());
        reserva.setClienteTelefono(requestDto.clienteTelefono());
        reserva.setSede(sede);
        reserva.setUsuario(usuario);
        reserva.setFechaExpiracion(requestDto.fechaExpiracion());
        reserva.setEsManual(requestDto.esManual() != null && requestDto.esManual());
        reserva.setEstado("PENDIENTE");
        Reserva guardada = reservaRepository.save(reserva);

        long total = 0L;
        for (ReservaDetalleRequestDto detalleDto : requestDto.detalles()) {
            ReservaDetalle detalle = crearDetalle(guardada, sede, detalleDto);
            total += detalle.getSubtotal();
        }
        guardada.setTotal(total);
        return toResponse(reservaRepository.save(guardada));
    }

    @Override
    @Transactional
    public ReservaResponseDto cancelar(Integer id) {
        Reserva reserva = buscarReserva(id);
        if (!"PENDIENTE".equalsIgnoreCase(reserva.getEstado())) {
            throw new IllegalArgumentException("Solo se pueden cancelar reservas pendientes");
        }
        liberarReserva(reserva);
        reserva.setEstado("CANCELADA");
        return toResponse(reservaRepository.save(reserva));
    }

    @Override
    @Transactional
    public VentaResponseDto facturar(Integer id, String tipoDocumento, String metodoPago, Long montoPagado) {
        Reserva reserva = buscarReserva(id);
        if (!"PENDIENTE".equalsIgnoreCase(reserva.getEstado())) {
            throw new IllegalArgumentException("Solo se pueden facturar reservas pendientes");
        }

        liberarReserva(reserva);
        VentaRequestDto ventaRequest = new VentaRequestDto(
                tipoDocumento == null || tipoDocumento.isBlank() ? "BOLETA" : tipoDocumento,
                null,
                reserva.getCliente() == null ? null : reserva.getCliente().getId(),
                reserva.getClienteNombre(),
                reserva.getClienteDocumento(),
                reserva.getSede().getId(),
                reserva.getUsuario().getId(),
                reserva.getUsuario().getId(),
                metodoPago,
                montoPagado == null ? reserva.getTotal() : montoPagado,
                null,
                null,
                null,
                null,
                null,
                "Reserva " + reserva.getCodigo(),
                toVentaDetalles(reserva)
        );
        VentaResponseDto venta = salesService.registrarVenta(ventaRequest);
        reserva.setEstado("FACTURADA");
        reservaRepository.save(reserva);
        return venta;
    }

    private ReservaDetalle crearDetalle(Reserva reserva, Sede sede, ReservaDetalleRequestDto detalleDto) {
        Producto producto = detalleDto.productoId() == null ? null : productoRepository.findById(detalleDto.productoId())
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
        if (producto == null && (detalleDto.nombreManual() == null || detalleDto.nombreManual().isBlank())) {
            throw new IllegalArgumentException("El detalle debe tener producto o nombre manual");
        }

        if (producto != null) {
            bloquearStock(producto, sede, detalleDto.cantidad());
            if (Boolean.TRUE.equals(producto.getRequiereSerie())) {
                validarCantidadSeries(producto, detalleDto);
                marcarSeries(detalleDto.series(), EstadoUnidadProducto.RESERVADO_WEB, producto, sede);
            }
        }

        ReservaDetalle detalle = new ReservaDetalle();
        detalle.setReserva(reserva);
        detalle.setProducto(producto);
        detalle.setNombreManual(detalleDto.nombreManual());
        detalle.setCantidad(detalleDto.cantidad());
        detalle.setPrecioUnitario(detalleDto.precioUnitario());
        detalle.setSubtotal(detalleDto.precioUnitario() * detalleDto.cantidad());
        detalle.setSeries(seriesToText(detalleDto.series()));
        detalle.setSyncStatus(producto == null ? "MANUAL" : "PENDING");
        return reservaDetalleRepository.save(detalle);
    }

    private void bloquearStock(Producto producto, Sede sede, Integer cantidad) {
        StockSede stock = stockSedeRepository.findByProductoIdAndSedeId(producto.getId(), sede.getId())
                .orElseThrow(() -> new IllegalArgumentException("No hay stock para producto " + producto.getSku()));
        if (stock.getCantidad() < cantidad) {
            throw new IllegalArgumentException("Stock insuficiente para producto " + producto.getSku());
        }
        stock.setCantidad(stock.getCantidad() - cantidad);
        stockSedeRepository.save(stock);
    }

    private void liberarReserva(Reserva reserva) {
        for (ReservaDetalle detalle : reservaDetalleRepository.findByReservaId(reserva.getId())) {
            if (detalle.getProducto() != null) {
                StockSede stock = stockSedeRepository.findByProductoIdAndSedeId(detalle.getProducto().getId(), reserva.getSede().getId())
                        .orElseGet(StockSede::new);
                stock.setProducto(detalle.getProducto());
                stock.setSede(reserva.getSede());
                stock.setCantidad((stock.getCantidad() == null ? 0 : stock.getCantidad()) + detalle.getCantidad());
                stockSedeRepository.save(stock);
                marcarSeries(textToSeries(detalle.getSeries()), EstadoUnidadProducto.DISPONIBLE, detalle.getProducto(), reserva.getSede());
            }
        }
    }

    private void validarCantidadSeries(Producto producto, ReservaDetalleRequestDto detalleDto) {
        int cantidadSeries = detalleDto.series() == null ? 0 : detalleDto.series().size();
        if (cantidadSeries != detalleDto.cantidad()) {
            throw new IllegalArgumentException("El producto " + producto.getSku() + " requiere " + detalleDto.cantidad() + " series");
        }
    }

    private void marcarSeries(List<String> series, EstadoUnidadProducto estado, Producto producto, Sede sede) {
        if (series == null) {
            return;
        }
        for (String numeroSerie : series) {
            UnidadProducto unidad = unidadProductoRepository.findByNumeroSerie(numeroSerie)
                    .orElseThrow(() -> new ResourceNotFoundException("Serie " + numeroSerie + " no se encuentra"));
            if (!unidad.getProducto().getId().equals(producto.getId()) || !unidad.getSede().getId().equals(sede.getId())) {
                throw new IllegalArgumentException("Serie no pertenece al producto o sede indicada: " + numeroSerie);
            }
            if (estado == EstadoUnidadProducto.RESERVADO_WEB && unidad.getEstado() != EstadoUnidadProducto.DISPONIBLE) {
                throw new IllegalArgumentException("Serie no disponible: " + numeroSerie);
            }
            unidad.setEstado(estado);
            unidadProductoRepository.save(unidad);
        }
    }

    private List<VentaDetalleRequestDto> toVentaDetalles(Reserva reserva) {
        List<VentaDetalleRequestDto> detalles = new ArrayList<>();
        for (ReservaDetalle detalle : reservaDetalleRepository.findByReservaId(reserva.getId())) {
            if (detalle.getProducto() == null) {
                continue;
            }
            detalles.add(new VentaDetalleRequestDto(
                    detalle.getProducto().getId(),
                    detalle.getCantidad(),
                    detalle.getPrecioUnitario(),
                    textToSeries(detalle.getSeries())
            ));
        }
        if (detalles.isEmpty()) {
            throw new IllegalArgumentException("La reserva no tiene productos facturables");
        }
        return detalles;
    }

    private Reserva buscarReserva(Integer id) {
        return reservaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reserva no encontrada"));
    }

    private String generarCodigo() {
        return "RES-" + LocalDate.now().toString().replace("-", "") + "-" + System.currentTimeMillis();
    }

    private String seriesToText(List<String> series) {
        return series == null || series.isEmpty() ? null : String.join(",", series);
    }

    private List<String> textToSeries(String series) {
        if (series == null || series.isBlank()) {
            return List.of();
        }
        return List.of(series.split(","));
    }

    private ReservaResponseDto toResponse(Reserva reserva) {
        List<ReservaDetalleResponseDto> detalles = reservaDetalleRepository.findByReservaId(reserva.getId())
                .stream().map(this::toDetalleResponse).toList();
        return new ReservaResponseDto(
                reserva.getId(),
                reserva.getCodigo(),
                reserva.getCliente() == null ? null : reserva.getCliente().getId(),
                reserva.getClienteNombre(),
                reserva.getClienteDocumento(),
                reserva.getClienteTelefono(),
                reserva.getSede().getId(),
                reserva.getSede().getNombre(),
                reserva.getEstado(),
                reserva.getFechaExpiracion(),
                reserva.getTotal(),
                MoneyUtils.centimosAString(reserva.getTotal()),
                reserva.getEsManual(),
                reserva.getUsuario().getId(),
                reserva.getUsuario().getUsername(),
                detalles,
                reserva.getCreatedAt()
        );
    }

    private ReservaDetalleResponseDto toDetalleResponse(ReservaDetalle detalle) {
        return new ReservaDetalleResponseDto(
                detalle.getId(),
                detalle.getProducto() == null ? null : detalle.getProducto().getId(),
                detalle.getProducto() == null ? null : detalle.getProducto().getNombre(),
                detalle.getNombreManual(),
                detalle.getCantidad(),
                detalle.getPrecioUnitario(),
                MoneyUtils.centimosAString(detalle.getPrecioUnitario()),
                detalle.getSubtotal(),
                MoneyUtils.centimosAString(detalle.getSubtotal()),
                detalle.getSeries(),
                detalle.getSyncStatus()
        );
    }
}
