package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "envios")
public class EnvioDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long envio_id;

    private LocalDateTime fecha_envio;
    private String estado_envio;

    @ManyToOne
    @JoinColumn(name = "pedido_id")
    private PedidoDto pedido;

    @ManyToOne
    @JoinColumn(name = "direccion_id")
    private DireccionDto direccion;

}