package com.StockGame.StockGame.services;

import com.StockGame.StockGame.models.Disco;
import com.StockGame.StockGame.repositories.DiscoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DiscoService {
    private final DiscoRepository discoRepository;

    public DiscoService(DiscoRepository discoRepository) {
        this.discoRepository = discoRepository;
    }

    public Disco save(Disco disco) {
        return discoRepository.save(disco);
    }

    public List<Disco> findAll() {
        return discoRepository.findAll();
    }

    public Optional<Disco> findById(Long id) {
        return discoRepository.findById(id);
    }

    public void delete(Long id) {
        discoRepository.deleteById(id);
    }
}
