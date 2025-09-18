package com.StockGame.StockGame.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "chasis")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Chasis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long chasisId;

    private String formato;
    private String puertosExternos;
    private int numeroVentiladores;
    
    @Column(length = 1000)
    private String otrasCaracteristicas;

    @ManyToOne
    @JoinColumn(name = "marca_id")
    private Marca marca;

    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private TipoProducto tipo;
}
