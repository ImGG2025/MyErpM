package com.gustavo.backend.modules.documents.controller;

import com.gustavo.backend.common.enums.EstadoGeneral;
import com.gustavo.backend.modules.documents.dto.SerieRequestDto;
import com.gustavo.backend.modules.documents.dto.SerieResponseDto;
import com.gustavo.backend.modules.documents.service.DocumentoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/series")
public class DocumentoController {
    private final DocumentoService documentoService;

    public DocumentoController(DocumentoService documentoService) {
        this.documentoService = documentoService;
    }

    @GetMapping
    public List<SerieResponseDto> listar(@RequestParam(required = false) Integer sedeId,
                                         @RequestParam(required = false) EstadoGeneral estado) {
        return documentoService.listarSeries(sedeId, estado);
    }

    @GetMapping("/{id}")
    public SerieResponseDto obtener(@PathVariable Integer id) {
        return documentoService.obtenerSerie(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SerieResponseDto crear(@Valid @RequestBody SerieRequestDto requestDto) {
        return documentoService.crearSerie(requestDto);
    }

    @PutMapping("/{id}")
    public SerieResponseDto actualizar(@PathVariable Integer id,
                                       @Valid @RequestBody SerieRequestDto requestDto) {
        return documentoService.actualizarSerie(id, requestDto);
    }

    @PatchMapping("/{id}/estado")
    public SerieResponseDto actualizarEstado(@PathVariable Integer id,
                                             @RequestParam EstadoGeneral estado) {
        return documentoService.actualizarEstado(id, estado);
    }

    @PatchMapping("/{id}/siguiente")
    public SerieResponseDto generarSiguiente(@PathVariable Integer id) {
        return documentoService.generarSiguiente(id);
    }

    @DeleteMapping("/{id}")
    public SerieResponseDto eliminar(@PathVariable Integer id) {
        return documentoService.actualizarEstado(id, EstadoGeneral.INACTIVO);
    }
}
