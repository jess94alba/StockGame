package com.StockGame.StockGame.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "monitores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Monitor extends Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long monitorId;

    private int pulgadas;
    private int frecuencia;
    private String resolucion;
    private String panel;
    private String respuesta;
    private String conexion;
    private String curvatura;
    private String otrasCaracteristicas;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "marca_id")
    private Marca marca;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo_id")
    private TipoProducto tipo;
}
