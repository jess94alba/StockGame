package com.StockGame.StockGame.services;

import com.StockGame.StockGame.models.Procesador;
import com.StockGame.StockGame.repositories.ProcesadorRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProcesadorService {
    private final ProcesadorRepository procesadorRepository;

    public ProcesadorService(ProcesadorRepository procesadorRepository) {
        this.procesadorRepository = procesadorRepository;
    }

    public Procesador save(Procesador procesador) {
        return procesadorRepository.save(procesador);
    }

    public List<Procesador> findAll() {
        return procesadorRepository.findAll();
    }

    public Optional<Procesador> findById(Long id) {
        return procesadorRepository.findById(id);
    }

    public void delete(Long id) {
        procesadorRepository.deleteById(id);
    }
}
