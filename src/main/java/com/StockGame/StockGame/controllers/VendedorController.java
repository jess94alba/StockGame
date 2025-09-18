package com.StockGame.StockGame.controllers;

import com.StockGame.StockGame.dtos.EnsamblajeDto;
import com.StockGame.StockGame.dtos.EnvioDto;
import com.StockGame.StockGame.dtos.ProductoDto;
import com.StockGame.StockGame.mappers.EnsamblajeMapper;
import com.StockGame.StockGame.mappers.EnvioMapper;
import com.StockGame.StockGame.mappers.ProductoMapper;
import com.StockGame.StockGame.models.Ensamblaje;
import com.StockGame.StockGame.models.Envio;
import com.StockGame.StockGame.models.Producto;
import com.StockGame.StockGame.services.VendedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vendedor")
public class VendedorController {

    @Autowired
    private VendedorService vendedorService;

    @Autowired
    private ProductoMapper productoMapper;

    @Autowired
    private EnsamblajeMapper ensamblajeMapper;

    @Autowired
    private EnvioMapper envioMapper;

    @GetMapping("/productos")
    public List<ProductoDto> listarProductosCon30() {
        List<Producto> productos = vendedorService.listarProductosCon30();
        return productoMapper.toDtoList(productos);
    }

    @PostMapping("/ensamblajes")
    public EnsamblajeDto generarEnsamblaje(@RequestBody EnsamblajeDto ensamblajeDto) {
        Ensamblaje ensamblaje = ensamblajeMapper.toEntity(ensamblajeDto);
        return ensamblajeMapper.toDto(vendedorService.generarEnsamblaje(ensamblaje));
    }

    @PostMapping("/envios")
    public EnvioDto generarEnvio(@RequestBody EnvioDto envioDto) {
        Envio envio = envioMapper.toEntity(envioDto);
        return envioMapper.toDto(vendedorService.generarEnvio(envio));
    }
}
