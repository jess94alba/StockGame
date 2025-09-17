package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "ensamblajes")
public class EnsamblajeDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ensamblaje_id;
    private LocalDateTime fecha_ensamblaje;
    private String estado;

    @ManyToOne
    @JoinColumn(name = "pedido_id")
    private PedidoDto pedido;

}
