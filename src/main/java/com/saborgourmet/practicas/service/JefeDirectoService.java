package com.saborgourmet.practicas.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.saborgourmet.practicas.model.JefeDirecto;
import com.saborgourmet.practicas.repository.JefeDirectoRepository;
import com.saborgourmet.practicas.repository.PracticaProfesionalRepository;

/**
 * Gestiona las operaciones de los jefes directos de las prácticas.
 */
@Service
@Transactional
public class JefeDirectoService {

    private final JefeDirectoRepository jefeDirectoRepository;
    private final PracticaProfesionalRepository practicaRepository;

    public JefeDirectoService(
            JefeDirectoRepository jefeDirectoRepository,
            PracticaProfesionalRepository practicaRepository) {
        this.jefeDirectoRepository = jefeDirectoRepository;
        this.practicaRepository = practicaRepository;
    }

    public JefeDirecto guardar(JefeDirecto jefe) {
        if (jefeDirectoRepository.existsByCorreo(jefe.getCorreo())) {
            throw new IllegalArgumentException(
                    "Ya existe un jefe directo registrado con ese correo.");
        }

        return jefeDirectoRepository.save(jefe);
    }

    @Transactional(readOnly = true)
    public List<JefeDirecto> listarTodos() {
        return jefeDirectoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public JefeDirecto buscarPorId(Long id) {
        return jefeDirectoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró el jefe directo con ID: " + id));
    }

    public JefeDirecto actualizar(Long id, JefeDirecto datos) {
        JefeDirecto jefe = buscarPorId(id);

        if (!jefe.getCorreo().equalsIgnoreCase(datos.getCorreo())
                && jefeDirectoRepository.existsByCorreo(datos.getCorreo())) {
            throw new IllegalArgumentException(
                    "Ya existe otro jefe directo con ese correo.");
        }

        jefe.setNombreCompleto(datos.getNombreCompleto());
        jefe.setCargo(datos.getCargo());
        jefe.setCorreo(datos.getCorreo());
        jefe.setTelefono(datos.getTelefono());

        return jefeDirectoRepository.save(jefe);
    }

    public void eliminar(Long id) {
        if (practicaRepository.existsByJefeDirectoId(id)) {
            throw new IllegalArgumentException(
                    "No se puede eliminar el jefe directo porque está asociado a prácticas profesionales.");
        }

        JefeDirecto jefe = buscarPorId(id);
        jefeDirectoRepository.delete(jefe);
    }
}
