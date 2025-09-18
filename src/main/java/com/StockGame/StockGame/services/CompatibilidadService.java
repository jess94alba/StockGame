package com.StockGame.StockGame.services;

import com.StockGame.StockGame.models.*;
import com.StockGame.StockGame.repositories.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CompatibilidadService {
    private final ProcesadorRepository procesadorRepo;
    private final BoardRepository boardRepo;
    private final RamRepository ramRepo;
    private final DiscoRepository discoRepo;
    private final TarjetaVideoRepository gpuRepo;
    private final FuenteRepository fuenteRepo;
    private final RefrigeracionRepository refrRepo;

    public CompatibilidadService(ProcesadorRepository p, BoardRepository b, RamRepository r,
                                 DiscoRepository d, TarjetaVideoRepository g, FuenteRepository f,
                                 RefrigeracionRepository rf) {
        this.procesadorRepo = p; this.boardRepo = b; this.ramRepo = r;
        this.discoRepo = d; this.gpuRepo = g; this.fuenteRepo = f; this.refrRepo = rf;
    }

    // Si eliges board:
    public List<Procesador> procesadoresPorSocket(String socketNombre) {
        return procesadorRepo.findBySocket_Nombre(socketNombre);
    }
    public List<Ram> ramsPorTipoMemoria(String tipoNombre) {
        return ramRepo.findByTipoMemoria_Nombre(tipoNombre);
    }
    public List<Disco> discosPorTipo(String tipoDiscoNombre) {
        return discoRepo.findByTipoDisco_Nombre(tipoDiscoNombre);
    }
    public List<Refrigeracion> coolerPorSocket(String socketNombre) {
        return refrRepo.findBySocketCompatible_Nombre(socketNombre);
    }

    // Si eliges gpu:
    public List<Fuente> fuentesPorWattsMinimo(int watts) {
        return fuenteRepo.findByPotencia_WattsGreaterThanEqual(watts);
    }

    // Si eliges procesador:
    public List<Board> boardsPorSocket(String socketNombre) {
        return boardRepo.findBySocket_Nombre(socketNombre);
    }
}
