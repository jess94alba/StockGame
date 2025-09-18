package com.StockGame.StockGame.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "rams")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ram {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ramId;

    @ManyToOne
    @JoinColumn(name = "tipo_memoria_id")
    private TipoMemoria tipoMemoria;

    @ManyToOne
    @JoinColumn(name = "marca_id")
    private Marca marca;

    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private TipoProducto tipo;

    private int capacidadGB;
    private String velocidad;
    private String latencia;
    private String formato;
    private String voltaje;
    private String disipador;
    private String rgb;
    private String otrasCaracteristicas;
}
