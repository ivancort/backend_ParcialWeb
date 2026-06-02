package com.edu.javeriana.backend.service;

import com.edu.javeriana.backend.dto.TorneoDTO;
import com.edu.javeriana.backend.exception.ResourceNotFoundException;
import com.edu.javeriana.backend.model.Torneo;
import com.edu.javeriana.backend.repository.TorneoRepository;
import com.edu.javeriana.backend.service.interfaces.ITorneoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TorneoService implements ITorneoService {

    private static final String TORNEO_NOT_FOUND = "Torneo no encontrado con id: ";

    private final TorneoRepository torneoRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public TorneoDTO crearTorneo(TorneoDTO dto) {
        log.info("Creando nuevo torneo: {}", dto.getNombre());
        Torneo torneo = modelMapper.map(dto, Torneo.class);
        torneo.setId(null); // asegurar que es nuevo
        Torneo guardado = torneoRepository.save(torneo);
        return modelMapper.map(guardado, TorneoDTO.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TorneoDTO> listarTorneos() {
        log.info("Listando todos los torneos");
        return torneoRepository.findAll()
                .stream()
                .map(t -> modelMapper.map(t, TorneoDTO.class))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TorneoDTO obtenerTorneoPorId(Long id) {
        log.info("Buscando torneo con id: {}", id);
        Torneo torneo = torneoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(TORNEO_NOT_FOUND + id));
        return modelMapper.map(torneo, TorneoDTO.class);
    }

    @Override
    @Transactional
    public TorneoDTO actualizarTorneo(Long id, TorneoDTO dto) {
        log.info("Actualizando torneo con id: {}", id);
        Torneo torneo = torneoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(TORNEO_NOT_FOUND + id));

        torneo.setNombre(dto.getNombre());
        torneo.setDeporte(dto.getDeporte());
        torneo.setFechaInicio(dto.getFechaInicio());
        torneo.setCiudad(dto.getCiudad());

        Torneo actualizado = torneoRepository.save(torneo);
        return modelMapper.map(actualizado, TorneoDTO.class);
    }

    @Override
    @Transactional
    public void eliminarTorneo(Long id) {
        log.info("Eliminando torneo con id: {}", id);
        Torneo torneo = torneoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(TORNEO_NOT_FOUND + id));
        torneoRepository.delete(torneo);
    }
}
