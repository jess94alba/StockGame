package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Entity
@Table(name = "procesadores")

@EqualsAndHashCode(callSuper = false)
public class ProcesadorDto extends ProductoDto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long procesador_id;

    private String velocidad;
    private int nucleos;
    private int hilos;
    private String cache;
    private String grafica_integrada;
    private String tecnologia;
    private String consumo;
    private String arquitectura;
    private String bus;
    @Column(nullable = true)
    private String otras_caracteristicas;

    @ManyToOne
    @JoinColumn(name = "socket_id")
    private SocketDto socket;

    @ManyToOne
    @JoinColumn(name = "marca_id")
    private MarcaDto marca;

    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private TipoProductoDto tipo;
}