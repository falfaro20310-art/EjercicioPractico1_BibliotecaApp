package org.tu.biblioteca.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import org.tu.biblioteca.domain.Categoria;
import org.tu.biblioteca.repository.CategoriaRepository;
import org.tu.biblioteca.service.CategoriaService;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public List<Categoria> listarCategorias() {
        return categoriaRepository.findAll();
    }

    @Override
    public void guardar(Categoria categoria) {
        categoriaRepository.save(categoria);
    }

    @Override
    public void eliminar(Long id) {
        categoriaRepository.deleteById(id);
    }
}

