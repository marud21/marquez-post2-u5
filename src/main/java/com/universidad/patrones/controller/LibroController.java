package com.universidad.patrones.controller;

import com.universidad.patrones.model.Libro;
import com.universidad.patrones.service.LibroService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
@Tag(name = "Libros v1", description = "CRUD directo sobre la entidad Libro (Post-Contenido 1)")
public class LibroController {

    private final LibroService service;

    public LibroController(LibroService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar todos los libros")
    public List<Libro> listar() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener libro por ID")
    public ResponseEntity<Libro> obtener(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear nuevo libro")
    public ResponseEntity<Libro> crear(@RequestBody @Valid Libro libro) {
        return ResponseEntity.status(201).body(service.save(libro));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar libro por ID")
    public ResponseEntity<Libro> actualizar(@PathVariable Long id,
                                             @RequestBody @Valid Libro datos) {
        return ResponseEntity.ok(service.update(id, datos));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar libro por ID")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    @Operation(summary = "Buscar libros por palabra en el título")
    public List<Libro> buscar(@RequestParam String q) {
        return service.buscarPorPalabra(q);
    }
}
