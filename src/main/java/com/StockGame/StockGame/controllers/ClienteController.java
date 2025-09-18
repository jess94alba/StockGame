package com.StockGame.StockGame.controllers;

import com.StockGame.StockGame.dtos.PedidoDto;
import com.StockGame.StockGame.dtos.ProductoDto;
import com.StockGame.StockGame.mappers.PedidoMapper;
import com.StockGame.StockGame.mappers.ProductoMapper;
import com.StockGame.StockGame.models.Pedido;
import com.StockGame.StockGame.models.Producto;
import com.StockGame.StockGame.services.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private ProductoMapper productoMapper;

    @Autowired
    private PedidoMapper pedidoMapper;

    @GetMapping("/productos")
    public List<ProductoDto> listarProductosCon40() {
        return productoMapper.toDtoList(clienteService.listarProductosCon40());
    }

    @PostMapping("/pedidos")
    public PedidoDto crearPedido(@RequestBody PedidoDto pedidoDto) {
        Pedido pedido = pedidoMapper.toEntity(pedidoDto);
        return pedidoMapper.toDto(clienteService.crearPedido(pedido));
    }

    @GetMapping("/productos/compatibilidad")
    public List<ProductoDto> filtrarCompatibilidad(@RequestParam String criterio) {
        List<Producto> productos = clienteService.filtrarPorCompatibilidad(criterio);
        return productoMapper.toDtoList(productos);
    }

    @PutMapping("/pedidos/{id}/autorizar")
    public PedidoDto autorizarCompra(@PathVariable Long id, @RequestParam String estado) {
        Pedido pedido = clienteService.autorizarCompra(id, estado);
        return pedidoMapper.toDto(pedido);
    }
}
