package org.tu.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tu.biblioteca.domain.Queja;

public interface QuejaRepository extends JpaRepository<Queja, Long> {
}

