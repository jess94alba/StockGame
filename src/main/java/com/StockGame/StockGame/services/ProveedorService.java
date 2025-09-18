package com.StockGame.StockGame.services;

import com.StockGame.StockGame.models.Pedido;
import com.StockGame.StockGame.models.Producto;
import com.StockGame.StockGame.repositories.PedidoRepository;
import com.StockGame.StockGame.repositories.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProveedorService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    // CRUD Productos
    public Producto crearProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    public Producto actualizarProducto(Long id, Producto producto) {
        producto.setProducto_id(id);
        return productoRepository.save(producto);
    }

    public void eliminarProducto(Long id) {
        productoRepository.deleteById(id);
    }

    // Ver pedidos
    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }

    // Cambiar estado del pedido
    public Pedido cambiarEstadoPedido(Long id, String estado) {
        Pedido pedido = pedidoRepository.findById(id).orElseThrow();
        pedido.setEstado(estado);
        return pedidoRepository.save(pedido);
    }
}
