package com.StockGame.StockGame.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ensamblajes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ensamblaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ensamblajeId;

    @Column(nullable = false)
    private LocalDateTime fechaEnsamblaje;

    @Column(nullable = false, length = 50)
    private String estado;

    @ManyToOne(fetch = FetchType.LAZY) // Lazy para rendimiento
    @JoinColumn(name = "pedido_id", nullable = false)
    private Pedido pedido;
}
