package com.saborgourmet.practicas.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.saborgourmet.practicas.model.Profesor;

/**
 * Acceso a datos y operaciones CRUD de profesores.
 */
@Repository
public interface ProfesorRepository extends JpaRepository<Profesor, Long> {

    Optional<Profesor> findByCodigoInstitucional(String codigoInstitucional);

    boolean existsByCodigoInstitucional(String codigoInstitucional);

    boolean existsByCorreo(String correo);
}
