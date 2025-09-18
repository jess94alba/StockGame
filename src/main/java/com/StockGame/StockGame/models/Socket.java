package com.StockGame.StockGame.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "sockets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Socket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long socketId;

    private String nombre; // Ej: AM4, LGA1700
}
