package com.StockGame.StockGame.services;

import com.StockGame.StockGame.models.Refrigeracion;
import com.StockGame.StockGame.repositories.RefrigeracionRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RefrigeracionService {
    private final RefrigeracionRepository refrigeracionRepository;

    public RefrigeracionService(RefrigeracionRepository refrigeracionRepository) {
        this.refrigeracionRepository = refrigeracionRepository;
    }

    public Refrigeracion save(Refrigeracion refrigeracion) {
        return refrigeracionRepository.save(refrigeracion);
    }

    public List<Refrigeracion> findAll() {
        return refrigeracionRepository.findAll();
    }

    public Optional<Refrigeracion> findById(Long id) {
        return refrigeracionRepository.findById(id);
    }

    public void delete(Long id) {
        refrigeracionRepository.deleteById(id);
    }
}
