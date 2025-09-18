package com.StockGame.StockGame.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "procesadores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Procesador extends Producto {

    @ManyToOne
    @JoinColumn(name = "socket_id")
    private Socket socket;

    @ManyToOne
    @JoinColumn(name = "marca_id")
    private Marca marca;

    private String velocidad;
    private int nucleos;
    private int hilos;
    private String cache;
    private String graficaIntegrada;
    private String tecnologia;
    private String consumo;
    private String arquitectura;
    private String bus;

    @Column(length = 1000)
    private String otrasCaracteristicas;
}
