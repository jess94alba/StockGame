package com.StockGame.StockGame.services;

import com.StockGame.StockGame.models.Ram;
import com.StockGame.StockGame.repositories.RamRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RamService {
    private final RamRepository ramRepository;

    public RamService(RamRepository ramRepository) {
        this.ramRepository = ramRepository;
    }

    public Ram save(Ram ram) {
        return ramRepository.save(ram);
    }

    public List<Ram> findAll() {
        return ramRepository.findAll();
    }

    public Optional<Ram> findById(Long id) {
        return ramRepository.findById(id);
    }

    public void delete(Long id) {
        ramRepository.deleteById(id);
    }
}

