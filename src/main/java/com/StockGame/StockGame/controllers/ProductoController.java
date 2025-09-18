package com.StockGame.StockGame.controllers;

import com.StockGame.StockGame.models.*;
import com.StockGame.StockGame.services.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import java.util.*;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final BoardService boardService;
    private final ProcesadorService procesadorService;
    private final RamService ramService;
    private final CompatibilidadService compatibilidadService;
    private final TarjetaVideoService gpuService;
    private final FuenteService fuenteService;
    private final DiscoService discoService;
    private final RefrigeracionService refrigeracionService;

    public ProductoController(BoardService b, ProcesadorService p, RamService r,
                              CompatibilidadService c, TarjetaVideoService g, FuenteService f,
                              DiscoService d, RefrigeracionService rf){
        this.boardService = b; this.procesadorService = p; this.ramService = r;
        this.compatibilidadService = c; this.gpuService = g; this.fuenteService = f;
        this.discoService = d; this.refrigeracionService = rf;
    }

    // ----------------- CREAR PRODUCTOS (roles)
    @PostMapping("/board")
    @PreAuthorize("hasAnyRole('ROLE_PROVEEDOR','ROLE_ADMIN')")
    public Board crearBoard(@RequestBody Board board){ return boardService.save(board); }

    @PostMapping("/procesador")
    @PreAuthorize("hasAnyRole('ROLE_PROVEEDOR','ROLE_ADMIN')")
    public Procesador crearProcesador(@RequestBody Procesador p){ return procesadorService.save(p); }

    @PostMapping("/ram")
    @PreAuthorize("hasAnyRole('ROLE_PROVEEDOR','ROLE_ADMIN')")
    public Ram crearRam(@RequestBody Ram r){ return ramService.save(r); }

    // Vendedor crea ensamblajes/ envios: endpoints separados para eso (omito aquí)

    // ----------------- COMPATIBILIDAD
    // Si seleccionas board (por id)
    @GetMapping("/compatibilidad/board/{boardId}")
    public Map<String,Object> compatiblesPorBoard(@PathVariable Long boardId){
        Board board = boardService.findById(boardId).orElseThrow();
        String socket = board.getSocket().getNombre();
        String tipoMemoria = board.getTipoMemoria().getNombre();
        // discos: si board.almacenamiento tiene info sobre m.2 o no -> asumo que board admite ciertos tipos
        List<Procesador> prots = compatibilidadService.procesadoresPorSocket(socket);
        List<Ram> rams = compatibilidadService.ramsPorTipoMemoria(tipoMemoria);
        List<Disco> discos = compatibilidadService.discosPorTipo("M.2 NVMe"); // o dinámico según board
        List<Refrigeracion> coolers = compatibilidadService.coolerPorSocket(socket);

        return Map.of("procesadores", prots, "rams", rams, "discos", discos, "refrigeraciones", coolers);
    }

    // Si seleccionas procesador
    @GetMapping("/compatibilidad/procesador/{procId}")
    public Map<String,Object> compatiblesPorProcesador(@PathVariable Long procId){
        Procesador proc = procesadorService.findById(procId).orElseThrow();
        String socket = proc.getSocket().getNombre();
        List<Board> boards = compatibilidadService.boardsPorSocket(socket);
        List<Refrigeracion> coolers = compatibilidadService.coolerPorSocket(socket);
        // Ram se puede deducir si board de ejemplo o si procesador soporta tipo (esto depende de tu modelo)
        return Map.of("boards", boards, "refrigeraciones", coolers);
    }

    // Si seleccionas tarjeta de video
    @GetMapping("/compatibilidad/gpu/{gpuId}")
    public Map<String,Object> compatiblesPorGpu(@PathVariable Long gpuId) {
        TarjetaVideo gpu = gpuService.findById(gpuId).orElseThrow();
        int consumo = gpu.getPotenciaRequerida().getWatts();
        List<Fuente> fuentes = compatibilidadService.fuentesPorWattsMinimo(consumo);
        return Map.of("fuentes_recomendadas", fuentes);
    }
}
