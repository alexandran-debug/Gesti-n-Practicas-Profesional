package com.saborgourmet.practicas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.saborgourmet.practicas.model.Empresa;

/**
 * Acceso a datos y operaciones CRUD de empresas.
 */
@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, Long> {

    boolean existsByNombreIgnoreCase(String nombre);
}
