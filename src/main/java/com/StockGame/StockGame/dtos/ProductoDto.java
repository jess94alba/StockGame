package com.StockGame.StockGame.dtos;

import jakarta.persistence.*;
import lombok.Data;
@Data 
@Entity 
@Table(name = "productos") 
@Inheritance(strategy = InheritanceType.JOINED) 
public class ProductoDto { 
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long producto_id; 
    
    private int cantidad; 
    @Column(nullable = true)
    private String referencia; 
    @Column(nullable = true)
    private String caracteristicas; 
    private int valor; 
    
    @ManyToOne 
    @JoinColumn(name = "marca_id") 
    private MarcaDto marca; @ManyToOne 
    @JoinColumn(name = "tipo_id") 
    private TipoProductoDto tipo; 
}