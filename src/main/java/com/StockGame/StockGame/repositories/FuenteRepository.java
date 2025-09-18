package com.StockGame.StockGame.repositories;

import com.StockGame.StockGame.models.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FuenteRepository extends JpaRepository<Fuente, Long> {
    List<Fuente> findByPotencia_WattsGreaterThanEqual(int watts);
}