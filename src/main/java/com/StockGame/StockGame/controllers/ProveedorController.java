package com.StockGame.StockGame.controllers;

import com.StockGame.StockGame.dtos.PedidoDto;
import com.StockGame.StockGame.dtos.ProductoDto;
import com.StockGame.StockGame.mappers.PedidoMapper;
import com.StockGame.StockGame.mappers.ProductoMapper;
import com.StockGame.StockGame.models.Pedido;
import com.StockGame.StockGame.models.Producto;
import com.StockGame.StockGame.services.ProveedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/proveedor")
public class ProveedorController {

    @Autowired
    private ProveedorService proveedorService;

    @Autowired
    private ProductoMapper productoMapper;

    @Autowired
    private PedidoMapper pedidoMapper;

    @PostMapping("/productos")
    public ProductoDto crearProducto(@RequestBody ProductoDto productoDto) {
        Producto producto = productoMapper.toEntity(productoDto);
        return productoMapper.toDto(proveedorService.crearProducto(producto));
    }

    @GetMapping("/productos")
    public List<ProductoDto> listarProductos() {
        return productoMapper.toDtoList(proveedorService.listarProductos());
    }

    @PutMapping("/productos/{id}")
    public ProductoDto actualizarProducto(@PathVariable Long id, @RequestBody ProductoDto productoDto) {
        Producto producto = productoMapper.toEntity(productoDto);
        return productoMapper.toDto(proveedorService.actualizarProducto(id, producto));
    }

    @DeleteMapping("/productos/{id}")
    public void eliminarProducto(@PathVariable Long id) {
        proveedorService.eliminarProducto(id);
    }

    @GetMapping("/pedidos")
    public List<PedidoDto> listarPedidos() {
        return pedidoMapper.toDtoList(proveedorService.listarPedidos());
    }

    @PutMapping("/pedidos/{id}/estado")
    public PedidoDto cambiarEstadoPedido(@PathVariable Long id, @RequestParam String estado) {
        Pedido pedido = proveedorService.cambiarEstadoPedido(id, estado);
        return pedidoMapper.toDto(pedido);
    }
}
