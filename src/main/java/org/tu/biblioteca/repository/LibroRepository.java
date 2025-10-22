package org.tu.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tu.biblioteca.domain.Libro;

public interface LibroRepository extends JpaRepository<Libro, Long> {
}

