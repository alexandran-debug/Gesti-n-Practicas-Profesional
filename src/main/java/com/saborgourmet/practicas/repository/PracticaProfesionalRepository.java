package com.saborgourmet.practicas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.saborgourmet.practicas.model.PracticaProfesional;
import com.saborgourmet.practicas.model.EstadoPractica;

/**
 * Acceso a datos y operaciones CRUD de prácticas profesionales.
 */
@Repository
public interface PracticaProfesionalRepository
        extends JpaRepository<PracticaProfesional, Long> {

    /**
     * Obtiene las prácticas asociadas a un estudiante.
     */
    List<PracticaProfesional> findByEstudianteId(Long estudianteId);

    /**
     * Obtiene las prácticas supervisadas por un profesor.
     */
    List<PracticaProfesional> findByProfesorSupervisorId(Long profesorId);

    /**
     * Filtra las prácticas según su estado.
     */
    List<PracticaProfesional> findByEstado(EstadoPractica estado);

    /**
     * Comprueba si un estudiante tiene prácticas registradas.
     */
    boolean existsByEstudianteId(Long estudianteId);

    /**
     * Comprueba si un profesor supervisa prácticas.
     */
    boolean existsByProfesorSupervisorId(Long profesorId);

    /**
     * Comprueba si una empresa está asociada a prácticas.
     */
    boolean existsByEmpresaId(Long empresaId);

    /**
     * Comprueba si un jefe directo está asociado a prácticas.
     */
    boolean existsByJefeDirectoId(Long jefeDirectoId);
}
