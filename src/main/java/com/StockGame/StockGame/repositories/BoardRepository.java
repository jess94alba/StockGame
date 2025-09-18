package com.StockGame.StockGame.repositories;

import com.StockGame.StockGame.models.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BoardRepository extends JpaRepository<Board, Long> {
    List<Board> findBySocket_Nombre(String socketNombre);
    // extra: buscar por soporta tipo disco -> puedes agregar un campo booleano o lista de tipos soportados
}
