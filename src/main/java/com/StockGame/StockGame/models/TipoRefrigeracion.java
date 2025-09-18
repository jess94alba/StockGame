package com.StockGame.StockGame.models;

import jakarta.persistence.*;
import lombok.*;
import java.util.Set;

@Entity
@Table(name = "tipos_refrigeracion")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TipoRefrigeracion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tipoRefrigeracionId;

    private String nombre; // Ej: Aire, Líquida AIO, Custom Loop
    
    // Relación con los sockets compatibles
    @ManyToMany
    @JoinTable(
      name = "refrigeracion_socket", 
      joinColumns = @JoinColumn(name = "tipo_refrigeracion_id"), 
      inverseJoinColumns = @JoinColumn(name = "socket_id"))
    private Set<Socket> socketsCompatibles; // Relación muchos a muchos
}
