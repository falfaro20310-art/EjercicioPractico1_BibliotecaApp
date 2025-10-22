package org.tu.biblioteca.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import org.tu.biblioteca.domain.Queja;
import org.tu.biblioteca.repository.QuejaRepository;
import org.tu.biblioteca.service.QuejaService;

@Service
public class QuejaServiceImpl implements QuejaService {

    private final QuejaRepository quejaRepository;

    public QuejaServiceImpl(QuejaRepository quejaRepository) {
        this.quejaRepository = quejaRepository;
    }

    public void guardar(Queja queja) {
        quejaRepository.save(queja);
    }

    public List<Queja> listar() {
        return quejaRepository.findAll();
    }
}
