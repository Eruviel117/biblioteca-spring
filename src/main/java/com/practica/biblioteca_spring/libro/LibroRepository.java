package com.practica.biblioteca_spring.libro;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class LibroRepository {

    private final List<Libro> libros = List.of(
            new Libro(1L, "Cien años de soledad", "Gabriel García Márquez", 1967),
            new Libro(2L, "Pedro Páramo", "Juan Rulfo", 1955),
            new Libro(3L, "El principito", "Antoine de Saint-Exupéry", 1943)
    );

    public List<Libro> findAll() {
        return libros;
    }

    public Optional<Libro> findById(Long id) {
        return libros.stream()
                .filter(libro -> libro.id().equals(id))
                .findFirst();
    }
}