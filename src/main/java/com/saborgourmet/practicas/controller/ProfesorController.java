package com.saborgourmet.practicas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.saborgourmet.practicas.model.Profesor;
import com.saborgourmet.practicas.service.ProfesorService;

import jakarta.validation.Valid;

/**
 * Expone las operaciones CRUD de los perfiles de profesores.
 */
@RestController
@RequestMapping("/api/practicas/profesores")
public class ProfesorController {

    private final ProfesorService profesorService;

    public ProfesorController(ProfesorService profesorService) {
        this.profesorService = profesorService;
    }

    @PostMapping
    public ResponseEntity<Profesor> crear(
            @Valid @RequestBody Profesor profesor) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(profesorService.guardar(profesor));
    }

    @GetMapping
    public ResponseEntity<List<Profesor>> listar() {
        return ResponseEntity.ok(profesorService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Profesor> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(profesorService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Profesor> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Profesor profesor) {
        return ResponseEntity.ok(
                profesorService.actualizar(id, profesor));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        profesorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
