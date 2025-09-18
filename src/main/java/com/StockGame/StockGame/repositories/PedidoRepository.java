package com.StockGame.StockGame.repositories;

import com.StockGame.StockGame.models.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}

