package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "sockets")
public class SocketDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long socket_id;

    private String nombre; // AM4, LGA1700, etc.
}
