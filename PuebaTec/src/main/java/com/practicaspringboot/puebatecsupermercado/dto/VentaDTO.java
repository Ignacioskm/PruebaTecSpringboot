package com.practicaspringboot.puebatecsupermercado.dto;

import com.practicaspringboot.puebatecsupermercado.model.Sucursal;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class VentaDTO {
    // Datos de la venta
    private Long id;
    private LocalDate fecha;
    private String estado;
    // Total de la venta
    private Double total;
    // Datos de la sucursal
    private Long idSucursal;
    //Lista detalles
    private List<DetalleVentaDTO> detalle;
}
