package com.gustavo.backend.modules.inventory.service;

import com.gustavo.backend.common.enums.EstadoUnidadProducto;
import com.gustavo.backend.modules.inventory.dto.LoteInventarioRequestDto;
import com.gustavo.backend.modules.inventory.dto.LoteInventarioResponseDto;
import com.gustavo.backend.modules.inventory.dto.MovimientoInventarioRequestDto;
import com.gustavo.backend.modules.inventory.dto.MovimientoInventarioResponseDto;
import com.gustavo.backend.modules.inventory.dto.StockSedeRequestDto;
import com.gustavo.backend.modules.inventory.dto.StockSedeResponseDto;
import com.gustavo.backend.modules.inventory.dto.UnidadProductoRequestDto;
import com.gustavo.backend.modules.inventory.dto.UnidadProductoResponseDto;

import java.util.List;

public interface InventoryService {
    List<StockSedeResponseDto> listarStock(Integer productoId, Integer sedeId);
    StockSedeResponseDto obtenerStock(Integer id);
    StockSedeResponseDto guardarStock(StockSedeRequestDto requestDto);
    void eliminarStock(Integer id);

    List<LoteInventarioResponseDto> listarLotes(Integer productoId, Integer sedeId, Boolean soloDisponibles);
    LoteInventarioResponseDto obtenerLote(Integer id);
    LoteInventarioResponseDto crearLote(LoteInventarioRequestDto requestDto);
    LoteInventarioResponseDto actualizarLote(Integer id, LoteInventarioRequestDto requestDto);
    void eliminarLote(Integer id);

    List<UnidadProductoResponseDto> listarUnidades(Integer productoId, Integer sedeId, EstadoUnidadProducto estado);
    UnidadProductoResponseDto obtenerUnidad(Integer id);
    UnidadProductoResponseDto crearUnidad(UnidadProductoRequestDto requestDto);
    UnidadProductoResponseDto actualizarUnidad(Integer id, UnidadProductoRequestDto requestDto);
    void eliminarUnidad(Integer id);

    List<MovimientoInventarioResponseDto> listarMovimientos(Integer productoId, Integer sedeId, Integer usuarioId);
    MovimientoInventarioResponseDto obtenerMovimiento(Integer id);
    MovimientoInventarioResponseDto crearMovimiento(MovimientoInventarioRequestDto requestDto);
    MovimientoInventarioResponseDto actualizarMovimiento(Integer id, MovimientoInventarioRequestDto requestDto);
    void eliminarMovimiento(Integer id);
}
