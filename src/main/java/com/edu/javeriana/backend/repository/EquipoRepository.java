package com.edu.javeriana.backend.repository;

import com.edu.javeriana.backend.model.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EquipoRepository extends JpaRepository<Equipo, Long> {
    // Buscar todos los equipos que pertenecen a un torneo específico
    List<Equipo> findByTorneoId(Long torneoId);
}
