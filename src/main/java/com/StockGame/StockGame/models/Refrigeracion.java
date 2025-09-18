package com.StockGame.StockGame.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "refrigeraciones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Refrigeracion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long refrigeracionId;

    @ManyToOne
    @JoinColumn(name = "tipo_refrigeracion_id")
    private TipoRefrigeracion tipoRefrigeracion;

    @ManyToOne
    @JoinColumn(name = "socket_id")
    private Socket socketCompatible;

    @ManyToOne
    @JoinColumn(name = "marca_id")
    private Marca marca;

    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private TipoProducto tipo;

    private String tamanioRadiador;
    private String ventiladores;
    private String iluminacion;
    private String compatibilidadExtra;
    
    @Column(length = 1000)
    private String otrasCaracteristicas;
}
