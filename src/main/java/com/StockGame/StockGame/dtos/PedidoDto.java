package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "pedidos")
public class PedidoDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pedido_id;

    private LocalDateTime fecha;
    private String estado;

    // FK hacia usuario
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private UsuarioDto usuario;

    // Relación con detalle de pedidos
    @OneToMany(mappedBy = "pedido")
    private List<DetallePedidoDto> detalles;

    @OneToMany(mappedBy = "pedido")
    private List<EnsamblajeDto> ensamblajes;

    @OneToMany(mappedBy = "pedido")
    private List<EnvioDto> envios;
}
