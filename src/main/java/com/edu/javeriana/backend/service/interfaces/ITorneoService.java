package com.edu.javeriana.backend.service.interfaces;

import com.edu.javeriana.backend.dto.TorneoDTO;

import java.util.List;

public interface ITorneoService {

    TorneoDTO crearTorneo(TorneoDTO dto);

    List<TorneoDTO> listarTorneos();

    TorneoDTO obtenerTorneoPorId(Long id);

    TorneoDTO actualizarTorneo(Long id, TorneoDTO dto);

    void eliminarTorneo(Long id);
}
