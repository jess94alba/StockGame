package com.StockGame.StockGame.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tarjetasvideo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TarjetaVideo extends Producto {

    @ManyToOne
    @JoinColumn(name = "potencia_id")
    private Potencia potenciaRequerida;

    @ManyToOne
    @JoinColumn(name = "marca_id")
    private Marca marca;

    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private TipoProducto tipo;

    private String memoria;
    private String chipset;

    @Column(length = 1000)
    private String otrasCaracteristicas;
}
