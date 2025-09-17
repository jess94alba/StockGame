package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "boards")
public class BoardDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long board_id;

    private String chipset;
    private String almacenamiento;
    private String expansion;
    private String puertosExternos;
    private String video;
    @Column(nullable = true)
    private String otras_caracteristicas;

    
    @ManyToOne
    @JoinColumn(name = "socket_id")
    private SocketDto socket;

    @ManyToOne
    @JoinColumn(name = "tipo_memoria_id")
    private TipoMemoriaDto tipoMemoria;

    @ManyToOne
    @JoinColumn(name = "formato_id")
    private FormatoDto formato;

    @ManyToOne
    @JoinColumn(name = "marca_id")
    private MarcaDto marca;

    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private TipoProductoDto tipo;
}
