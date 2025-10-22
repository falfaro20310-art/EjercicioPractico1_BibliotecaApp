package org.tu.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tu.biblioteca.domain.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}

