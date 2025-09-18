package com.StockGame.StockGame.repositories;

import com.StockGame.StockGame.models.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProcesadorRepository extends JpaRepository<Procesador, Long> {
    List<Procesador> findBySocket_Nombre(String socketNombre);
}
