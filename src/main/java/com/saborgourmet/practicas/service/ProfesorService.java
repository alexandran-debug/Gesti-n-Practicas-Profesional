package com.saborgourmet.practicas.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.saborgourmet.practicas.model.Profesor;
import com.saborgourmet.practicas.repository.ProfesorRepository;
import com.saborgourmet.practicas.repository.PracticaProfesionalRepository;

/**
 * Gestiona las operaciones y reglas de negocio
 * relacionadas con los profesores supervisores.
 */
@Service
@Transactional
public class ProfesorService {

    private final ProfesorRepository profesorRepository;
    private final PracticaProfesionalRepository practicaRepository;

    public ProfesorService(
            ProfesorRepository profesorRepository,
            PracticaProfesionalRepository practicaRepository) {
        this.profesorRepository = profesorRepository;
        this.practicaRepository = practicaRepository;
    }

    public Profesor guardar(Profesor profesor) {
        if (profesorRepository.existsByCodigoInstitucional(
                profesor.getCodigoInstitucional())) {
            throw new IllegalArgumentException(
                    "El código institucional ya está registrado.");
        }

        if (profesorRepository.existsByCorreo(profesor.getCorreo())) {
            throw new IllegalArgumentException(
                    "El correo ya se encuentra registrado.");
        }

        return profesorRepository.save(profesor);
    }

    @Transactional(readOnly = true)
    public List<Profesor> listarTodos() {
        return profesorRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Profesor buscarPorId(Long id) {
        return profesorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró el profesor con ID: " + id));
    }

    public Profesor actualizar(Long id, Profesor datos) {
        Profesor profesor = buscarPorId(id);

        if (!profesor.getCodigoInstitucional().equals(
                datos.getCodigoInstitucional())
                && profesorRepository.existsByCodigoInstitucional(
                        datos.getCodigoInstitucional())) {
            throw new IllegalArgumentException(
                    "El código institucional ya pertenece a otro profesor.");
        }

        if (!profesor.getCorreo().equals(datos.getCorreo())
                && profesorRepository.existsByCorreo(datos.getCorreo())) {
            throw new IllegalArgumentException(
                    "El correo ya pertenece a otro profesor.");
        }

        profesor.setNombreCompleto(datos.getNombreCompleto());
        profesor.setCorreo(datos.getCorreo());
        profesor.setTelefono(datos.getTelefono());
        profesor.setDepartamento(datos.getDepartamento());
        profesor.setCodigoInstitucional(datos.getCodigoInstitucional());

        return profesorRepository.save(profesor);
    }

    public void eliminar(Long id) {
        if (practicaRepository.existsByProfesorSupervisorId(id)) {
            throw new IllegalArgumentException(
                    "No se puede eliminar el profesor porque supervisa prácticas profesionales.");
        }

        Profesor profesor = buscarPorId(id);
        profesorRepository.delete(profesor);
    }
}
