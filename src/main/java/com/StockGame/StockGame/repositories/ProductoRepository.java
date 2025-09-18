package com.StockGame.StockGame.repositories;

import com.StockGame.StockGame.models.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
