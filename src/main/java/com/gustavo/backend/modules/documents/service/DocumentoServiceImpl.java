package com.gustavo.backend.modules.documents.service;

import com.gustavo.backend.common.enums.EstadoGeneral;
import com.gustavo.backend.exceptions.ResourceNotFoundException;
import com.gustavo.backend.modules.documents.dto.SerieRequestDto;
import com.gustavo.backend.modules.documents.dto.SerieResponseDto;
import com.gustavo.backend.modules.documents.model.SerieDocumento;
import com.gustavo.backend.modules.documents.repository.SerieDocumentoRepository;
import com.gustavo.backend.modules.organization.sede.model.Sede;
import com.gustavo.backend.modules.organization.sede.repository.SedeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DocumentoServiceImpl implements DocumentoService {
    private final SerieDocumentoRepository serieDocumentoRepository;
    private final SedeRepository sedeRepository;

    public DocumentoServiceImpl(SerieDocumentoRepository serieDocumentoRepository,
                                SedeRepository sedeRepository) {
        this.serieDocumentoRepository = serieDocumentoRepository;
        this.sedeRepository = sedeRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<SerieResponseDto> listarSeries(Integer sedeId, EstadoGeneral estado) {
        List<SerieDocumento> series;
        if (sedeId != null) {
            series = serieDocumentoRepository.findBySedeId(sedeId);
        } else if (estado != null) {
            series = serieDocumentoRepository.findByEstado(estado);
        } else {
            series = serieDocumentoRepository.findAll();
        }
        return series.stream().map(this::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SerieResponseDto obtenerSerie(Integer id) {
        return toResponse(buscarSerie(id));
    }

    @Override
    @Transactional
    public SerieResponseDto crearSerie(SerieRequestDto requestDto) {
        Sede sede = buscarSede(requestDto.getSedeId());
        validarDuplicado(null, requestDto, sede);

        SerieDocumento serie = new SerieDocumento();
        aplicarDatos(serie, requestDto, sede);
        serie.setEstado(EstadoGeneral.ACTIVO);
        return toResponse(serieDocumentoRepository.save(serie));
    }

    @Override
    @Transactional
    public SerieResponseDto actualizarSerie(Integer id, SerieRequestDto requestDto) {
        SerieDocumento serie = buscarSerie(id);
        Sede sede = buscarSede(requestDto.getSedeId());
        validarDuplicado(id, requestDto, sede);
        aplicarDatos(serie, requestDto, sede);
        return toResponse(serieDocumentoRepository.save(serie));
    }

    @Override
    @Transactional
    public SerieResponseDto actualizarEstado(Integer id, EstadoGeneral estado) {
        SerieDocumento serie = buscarSerie(id);
        serie.setEstado(estado);
        return toResponse(serieDocumentoRepository.save(serie));
    }

    @Override
    @Transactional
    public SerieResponseDto generarSiguiente(Integer id) {
        SerieDocumento serie = buscarSerie(id);
        if (serie.getEstado() != EstadoGeneral.ACTIVO) {
            throw new IllegalArgumentException("Solo se puede generar correlativo para series activas");
        }
        serie.setCorrelativoActual(valor(serie.getCorrelativoActual()) + 1);
        return toResponse(serieDocumentoRepository.save(serie));
    }

    private void aplicarDatos(SerieDocumento serie, SerieRequestDto requestDto, Sede sede) {
        serie.setTipo(requestDto.getTipo().trim().toUpperCase());
        serie.setSerie(requestDto.getSerie().trim().toUpperCase());
        serie.setCorrelativoActual(valor(requestDto.getCorrelativoActual()));
        serie.setSede(sede);
    }

    private void validarDuplicado(Integer idActual, SerieRequestDto requestDto, Sede sede) {
        Integer sedeId = sede != null ? sede.getId() : null;
        serieDocumentoRepository.findByTipoAndSerieAndSedeId(
                requestDto.getTipo().trim().toUpperCase(),
                requestDto.getSerie().trim().toUpperCase(),
                sedeId
        ).ifPresent(existente -> {
            if (!existente.getId().equals(idActual)) {
                throw new IllegalArgumentException("Ya existe una serie con el mismo tipo, serie y sede");
            }
        });
    }

    private Sede buscarSede(Integer sedeId) {
        if (sedeId == null) {
            return null;
        }
        return sedeRepository.findById(sedeId)
                .orElseThrow(() -> new ResourceNotFoundException("Sede no encontrada"));
    }

    private SerieDocumento buscarSerie(Integer id) {
        return serieDocumentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Serie de documento no encontrada"));
    }

    private Integer valor(Integer correlativo) {
        return correlativo == null ? 0 : correlativo;
    }

    private SerieResponseDto toResponse(SerieDocumento serie) {
        SerieResponseDto dto = new SerieResponseDto();
        dto.setId(serie.getId());
        dto.setTipo(serie.getTipo());
        dto.setSerie(serie.getSerie());
        dto.setCorrelativoActual(serie.getCorrelativoActual());
        dto.setSiguienteCorrelativo(valor(serie.getCorrelativoActual()) + 1);
        if (serie.getSede() != null) {
            dto.setSedeId(serie.getSede().getId());
            dto.setSedeNombre(serie.getSede().getNombre());
        }
        dto.setEstado(serie.getEstado());
        dto.setCreatedAt(serie.getCreatedAt());
        dto.setUpdatedAt(serie.getUpdatedAt());
        return dto;
    }
}
