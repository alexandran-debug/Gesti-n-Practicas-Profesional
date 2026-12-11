package com.saborgourmet.practicas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.saborgourmet.practicas.model.PracticaProfesional;
import com.saborgourmet.practicas.service.PracticaProfesionalService;

import jakarta.validation.Valid;

/**
 * Expone las operaciones de gestión y seguimiento de prácticas profesionales.
 */
@RestController
@RequestMapping("/api/practicas")
public class PracticaProfesionalController {

    private final PracticaProfesionalService practicaService;

    public PracticaProfesionalController(
            PracticaProfesionalService practicaService) {
        this.practicaService = practicaService;
    }

    @PostMapping
    public ResponseEntity<PracticaProfesional> crear(
            @Valid @RequestBody PracticaProfesional practica) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(practicaService.guardar(practica));
    }

    @GetMapping
    public ResponseEntity<List<PracticaProfesional>> listar() {
        return ResponseEntity.ok(practicaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PracticaProfesional> buscar(
            @PathVariable Long id) {
        return ResponseEntity.ok(practicaService.buscarPorId(id));
    }

    @GetMapping("/estudiante/{estudianteId}")
    public ResponseEntity<List<PracticaProfesional>> listarPorEstudiante(
            @PathVariable Long estudianteId) {
        return ResponseEntity.ok(
                practicaService.listarPorEstudiante(estudianteId));
    }

    @GetMapping("/profesor/{profesorId}")
    public ResponseEntity<List<PracticaProfesional>> listarPorProfesor(
            @PathVariable Long profesorId) {
        return ResponseEntity.ok(
                practicaService.listarPorProfesor(profesorId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PracticaProfesional> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody PracticaProfesional practica) {
        return ResponseEntity.ok(
                practicaService.actualizar(id, practica));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        practicaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
