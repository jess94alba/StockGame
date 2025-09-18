package com.StockGame.StockGame.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "boards")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Board extends Producto {

    @ManyToOne
    @JoinColumn(name = "socket_id", nullable = false)
    private Socket socket;

    @ManyToOne
    @JoinColumn(name = "tipo_memoria_id", nullable = false)
    private TipoMemoria tipoMemoria;

    @ManyToOne
    @JoinColumn(name = "formato_id", nullable = false)
    private Formato formato;

    private String chipset;
    private String almacenamiento;   // Ejemplo: M.2 NVMe, M.2 SATA, etc.
    private String expansion;         // Slots PCIe, etc.
    private String puertosExternos;   // USB, HDMI, etc.
    private String videoSalida;       // Salidas de video integradas

    @Column(length = 1000)
    private String otrasCaracteristicas;
}
