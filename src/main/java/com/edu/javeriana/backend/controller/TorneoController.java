package com.edu.javeriana.backend.controller;

import com.edu.javeriana.backend.dto.TorneoDTO;
import com.edu.javeriana.backend.service.interfaces.ITorneoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/torneos")
@RequiredArgsConstructor
public class TorneoController {

    private final ITorneoService torneoService;

    // Crear un nuevo torneo
    @PostMapping
    public ResponseEntity<TorneoDTO> crearTorneo(@Valid @RequestBody TorneoDTO dto) {
        TorneoDTO response = torneoService.crearTorneo(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Listar todos los torneos registrados
    @GetMapping
    public ResponseEntity<List<TorneoDTO>> listarTorneos() {
        return ResponseEntity.ok(torneoService.listarTorneos());
    }

    // Consultar un torneo por su ID
    @GetMapping("/{id}")
    public ResponseEntity<TorneoDTO> obtenerTorneo(@PathVariable Long id) {
        return ResponseEntity.ok(torneoService.obtenerTorneoPorId(id));
    }

    // Actualizar los datos de un torneo existente
    @PutMapping("/{id}")
    public ResponseEntity<TorneoDTO> actualizarTorneo(
            @PathVariable Long id,
            @Valid @RequestBody TorneoDTO dto) {
        return ResponseEntity.ok(torneoService.actualizarTorneo(id, dto));
    }

    // Eliminar un torneo por su ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> eliminarTorneo(@PathVariable Long id) {
        torneoService.eliminarTorneo(id);
        return ResponseEntity.ok(Map.of("mensaje", "Torneo eliminado exitosamente"));
    }
}
