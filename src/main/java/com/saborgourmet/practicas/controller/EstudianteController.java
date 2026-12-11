package com.saborgourmet.practicas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.saborgourmet.practicas.model.Estudiante;
import com.saborgourmet.practicas.service.EstudianteService;

import jakarta.validation.Valid;

/**
 * Expone las operaciones CRUD de los perfiles de estudiantes.
 */
@RestController
@RequestMapping("/api/practicas/estudiantes")
public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @PostMapping
    public ResponseEntity<Estudiante> crear(
            @Valid @RequestBody Estudiante estudiante) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(estudianteService.guardar(estudiante));
    }

    @GetMapping
    public ResponseEntity<List<Estudiante>> listar() {
        return ResponseEntity.ok(estudianteService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(estudianteService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Estudiante estudiante) {
        return ResponseEntity.ok(
                estudianteService.actualizar(id, estudiante));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        estudianteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
