package com.practica.biblioteca_spring.libro;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LibroController {

    private final List<Libro> libros = List.of(
            new Libro(1L, "Cien años de soledad", "Gabriel García Márquez", 1967),
            new Libro(2L, "Pedro Páramo", "Juan Rulfo", 1955),
            new Libro(3L, "El principito", "Antoine de Saint-Exupéry", 1943)
    );

    @GetMapping("/libros/{id}")
    public ResponseEntity<Libro> buscarPorId(@PathVariable Long id) {
        return libros.stream()
                .filter(libro -> libro.id().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}