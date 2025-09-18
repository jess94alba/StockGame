package com.StockGame.StockGame.services;

import com.StockGame.StockGame.models.Ensamblaje;
import com.StockGame.StockGame.models.Envio;
import com.StockGame.StockGame.models.Producto;
import com.StockGame.StockGame.repositories.EnsamblajeRepository;
import com.StockGame.StockGame.repositories.EnvioRepository;
import com.StockGame.StockGame.repositories.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VendedorService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private EnsamblajeRepository ensamblajeRepository;

    @Autowired
    private EnvioRepository envioRepository;

    // Ver productos con 30% más
    public List<Producto> listarProductosCon30() {
        List<Producto> productos = productoRepository.findAll();
        productos.forEach(p -> p.setValor((int) (p.getValor() * 1.3)));
        return productos;
    }

    // Generar ensamblaje
    public Ensamblaje generarEnsamblaje(Ensamblaje ensamblaje) {
        return ensamblajeRepository.save(ensamblaje);
    }

    // Generar envío
    public Envio generarEnvio(Envio envio) {
        return envioRepository.save(envio);
    }
}
