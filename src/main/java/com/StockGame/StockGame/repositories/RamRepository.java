package com.StockGame.StockGame.repositories;

import com.StockGame.StockGame.models.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RamRepository extends JpaRepository<Ram, Long> {
    List<Ram> findByTipoMemoria_Nombre(String tipoNombre);
}
