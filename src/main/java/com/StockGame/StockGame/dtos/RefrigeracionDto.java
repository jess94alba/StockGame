package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "refrigeraciones")
public class RefrigeracionDto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long refrigeracion_id;

    private String tamanio_radiador;
    private String ventiladores;
    private String iluminacion;
    private String compatibilidad_extra; // Por si hay otras restricciones
    private String otras_caracteristicas;

    @ManyToOne
    @JoinColumn(name = "tipo_refrigeracion_id")
    private TipoRefrigeracionDto tipoRefrigeracion; // Aire o líquida

    @ManyToOne
    @JoinColumn(name = "socket_id")
    private SocketDto socketCompatible; // Socket con el que funciona
    
    @ManyToOne
    @JoinColumn(name = "marca_id")
    private MarcaDto marca;

    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private TipoProductoDto tipo;
}
