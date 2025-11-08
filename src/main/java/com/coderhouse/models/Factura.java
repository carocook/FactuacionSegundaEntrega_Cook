package com.coderhouse.models;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "Facturas")
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "Numero", nullable = false, unique = true)
    private String numero;

    @Column(name = "FechaEmision", nullable = false)
    private LocalDateTime fechaEmision = LocalDateTime.now();

    @Column(name = "Total", nullable = false)
    private float total;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;
}
