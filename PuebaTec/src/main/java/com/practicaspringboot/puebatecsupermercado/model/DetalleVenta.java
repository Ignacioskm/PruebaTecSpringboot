package com.practicaspringboot.puebatecsupermercado.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor

@Entity
public class DetalleVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Muchos detalles pueden estar asociados a una venta
    @ManyToOne
    private Venta venta;

    //Muchos detalles pueden estar asociados a un producto
    @ManyToOne
    private Producto prod;

    private Integer cantProd;
    private Double precio;

}
