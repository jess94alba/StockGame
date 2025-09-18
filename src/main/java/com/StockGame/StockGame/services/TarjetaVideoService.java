package com.StockGame.StockGame.services;

import com.StockGame.StockGame.models.TarjetaVideo;
import com.StockGame.StockGame.repositories.TarjetaVideoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TarjetaVideoService {
    private final TarjetaVideoRepository tarjetaVideoRepository;

    public TarjetaVideoService(TarjetaVideoRepository tarjetaVideoRepository) {
        this.tarjetaVideoRepository = tarjetaVideoRepository;
    }

    public TarjetaVideo save(TarjetaVideo tarjetaVideo) {
        return tarjetaVideoRepository.save(tarjetaVideo);
    }

    public List<TarjetaVideo> findAll() {
        return tarjetaVideoRepository.findAll();
    }

    public Optional<TarjetaVideo> findById(Long id) {
        return tarjetaVideoRepository.findById(id);
    }

    public void delete(Long id) {
        tarjetaVideoRepository.deleteById(id);
    }
}

