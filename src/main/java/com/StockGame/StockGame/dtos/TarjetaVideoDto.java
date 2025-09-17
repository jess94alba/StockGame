package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Entity
@Table(name = "tarjetasvideo")
@EqualsAndHashCode(callSuper = false)
public class TarjetaVideoDto extends ProductoDto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tarjeta_id;

    private String memoria;
    private String chipset;
    @Column(nullable = true)
    private String otras_caracteristicas;

    @ManyToOne
    @JoinColumn(name = "potencia_id")
    private PotenciaDto potenciaRequerida;

    @ManyToOne
    @JoinColumn(name = "marca_id")
    private MarcaDto marca;

    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private TipoProductoDto tipo;
}