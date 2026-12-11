package com.saborgourmet.practicas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.saborgourmet.practicas.model.JefeDirecto;

/**
 * Acceso a datos y operaciones CRUD de jefes directos.
 */
@Repository
public interface JefeDirectoRepository extends JpaRepository<JefeDirecto, Long> {

    boolean existsByCorreo(String correo);
}
