package com.practicaspringboot.puebatecsupermercado.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
public class Venta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate fecha;
    private String estado;
    private Double total;
    //Muchas ventas asociadas a una sucursal
    @ManyToOne
    private Sucursal sucursal;

    // Esto es para crear la bidireccionalidad
    @OneToMany (mappedBy = "venta")
    private List<DetalleVenta> detalle = new ArrayList<>();
}
