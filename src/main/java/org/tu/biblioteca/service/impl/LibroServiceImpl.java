package org.tu.biblioteca.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import org.tu.biblioteca.domain.Libro;
import org.tu.biblioteca.repository.LibroRepository;
import org.tu.biblioteca.service.LibroService;

@Service
public class LibroServiceImpl implements LibroService {

    private final LibroRepository libroRepository;

    public LibroServiceImpl(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    @Override
    public List<Libro> listarLibros() {
        return libroRepository.findAll();
    }

    @Override
    public void guardar(Libro libro) {
        libroRepository.save(libro);
    }

    @Override
    public void eliminar(Long id) {
        libroRepository.deleteById(id);
    }

    @Override
    public Libro obtenerPorId(Long id) {
        return libroRepository.findById(id).orElse(null);
    }
}

