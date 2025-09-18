package com.StockGame.StockGame.repositories;

import com.StockGame.StockGame.models.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RefrigeracionRepository extends JpaRepository<Refrigeracion, Long> {
    List<Refrigeracion> findBySocketCompatible_Nombre(String socketNombre);
}
