package com.StockGame.StockGame.services;

import com.StockGame.StockGame.models.Pedido;
import com.StockGame.StockGame.models.Producto;
import com.StockGame.StockGame.repositories.PedidoRepository;
import com.StockGame.StockGame.repositories.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    // Ver productos con 40% más
    public List<Producto> listarProductosCon40() {
        List<Producto> productos = productoRepository.findAll();
        productos.forEach(p -> p.setValor((int) (p.getValor() * 1.4)));
        return productos;
    }

    // Armar PC (simulamos pedido con varias piezas)
    public Pedido crearPedido(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    // Filtrar compatibilidad
    public List<Producto> filtrarPorCompatibilidad(String criterio) {
        return productoRepository.findAll()
                .stream()
                .filter(p -> p.getCaracteristicas() != null && p.getCaracteristicas().contains(criterio))
                .toList();
    }

    // Autorizar ensamblaje o compra
    public Pedido autorizarCompra(Long pedidoId, String estado) {
        Pedido pedido = pedidoRepository.findById(pedidoId).orElseThrow();
        pedido.setEstado(estado);
        return pedidoRepository.save(pedido);
    }
}
