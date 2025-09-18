package com.StockGame.StockGame.services;

import com.StockGame.StockGame.models.Fuente;
import com.StockGame.StockGame.repositories.FuenteRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class FuenteService {
    private final FuenteRepository fuenteRepository;

    public FuenteService(FuenteRepository fuenteRepository) {
        this.fuenteRepository = fuenteRepository;
    }

    public Fuente save(Fuente fuente) {
        return fuenteRepository.save(fuente);
    }

    public List<Fuente> findAll() {
        return fuenteRepository.findAll();
    }

    public Optional<Fuente> findById(Long id) {
        return fuenteRepository.findById(id);
    }

    public void delete(Long id) {
        fuenteRepository.deleteById(id);
    }
}
