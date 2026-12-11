package com.saborgourmet.practicas.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.saborgourmet.practicas.model.Estudiante;
import com.saborgourmet.practicas.repository.EstudianteRepository;
import com.saborgourmet.practicas.repository.PracticaProfesionalRepository;

/**
 * Gestiona las operaciones y reglas de negocio
 * relacionadas con los estudiantes.
 */
@Service
@Transactional
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;
    private final PracticaProfesionalRepository practicaRepository;

    public EstudianteService(
            EstudianteRepository estudianteRepository,
            PracticaProfesionalRepository practicaRepository) {
        this.estudianteRepository = estudianteRepository;
        this.practicaRepository = practicaRepository;
    }

    public Estudiante guardar(Estudiante estudiante) {
        if (estudianteRepository.existsByMatricula(estudiante.getMatricula())) {
            throw new IllegalArgumentException(
                    "La matrícula ya se encuentra registrada.");
        }

        if (estudianteRepository.existsByCorreo(estudiante.getCorreo())) {
            throw new IllegalArgumentException(
                    "El correo ya se encuentra registrado.");
        }

        return estudianteRepository.save(estudiante);
    }

    @Transactional(readOnly = true)
    public List<Estudiante> listarTodos() {
        return estudianteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Estudiante buscarPorId(Long id) {
        return estudianteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró el estudiante con ID: " + id));
    }

    public Estudiante actualizar(Long id, Estudiante datos) {
        Estudiante estudiante = buscarPorId(id);

        if (!estudiante.getMatricula().equals(datos.getMatricula())
                && estudianteRepository.existsByMatricula(datos.getMatricula())) {
            throw new IllegalArgumentException(
                    "La matrícula ya pertenece a otro estudiante.");
        }

        if (!estudiante.getCorreo().equals(datos.getCorreo())
                && estudianteRepository.existsByCorreo(datos.getCorreo())) {
            throw new IllegalArgumentException(
                    "El correo ya pertenece a otro estudiante.");
        }

        estudiante.setNombreCompleto(datos.getNombreCompleto());
        estudiante.setCorreo(datos.getCorreo());
        estudiante.setTelefono(datos.getTelefono());
        estudiante.setCarrera(datos.getCarrera());
        estudiante.setMatricula(datos.getMatricula());

        return estudianteRepository.save(estudiante);
    }

    public void eliminar(Long id) {

        if (practicaRepository.existsByEstudianteId(id)) {
            throw new IllegalArgumentException(
                    "No se puede eliminar el estudiante porque tiene prácticas profesionales asociadas.");
        }

        Estudiante estudiante = buscarPorId(id);
        estudianteRepository.delete(estudiante);
    }
}
