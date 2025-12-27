package com.practicaspringboot.puebatecsupermercado.mapper;

import com.practicaspringboot.puebatecsupermercado.dto.DetalleVentaDTO;
import com.practicaspringboot.puebatecsupermercado.dto.ProductoDTO;
import com.practicaspringboot.puebatecsupermercado.dto.SucursalDTO;
import com.practicaspringboot.puebatecsupermercado.dto.VentaDTO;
import com.practicaspringboot.puebatecsupermercado.model.Producto;
import com.practicaspringboot.puebatecsupermercado.model.Sucursal;
import com.practicaspringboot.puebatecsupermercado.model.Venta;

import java.util.stream.Collectors;

public class Mapper {

    //Mapeo de Producto a ProductoDTO
    public static ProductoDTO toDTO(Producto p){
        if(p == null) return null;

        return ProductoDTO.builder()
                .id(p.getId())
                .nombre(p.getNombre())
                .categoria(p.getCategoria())
                .precio(p.getPrecio())
                .build();


    }

    //Mapeo de Sucursal a SucursalDTO
    public static SucursalDTO toDTO(Sucursal s){
        if(s == null) return null;

        return SucursalDTO.builder()
                .id(s.getId())
                .nombre(s.getNombre())
                .direccion(s.getDireccion())
                .build();
    }


    //Mapeo de Venta a VentaDTO
    public static VentaDTO toDTO(Venta v){
        if (v == null) return null;

        var detalle = v.getDetalle().stream().map(detalleVenta ->
                        DetalleVentaDTO.builder()
                                .id(detalleVenta.getProd().getId())
                                .nombreProd(detalleVenta.getProd().getNombre())
                                .cantProd(detalleVenta.getCantProd())
                                .precio(detalleVenta.getPrecio())
                                .subtotal(detalleVenta.getPrecio() * detalleVenta.getCantProd())
                                .build()


                ).toList();

        var total = detalle.stream().map(DetalleVentaDTO::getSubtotal).reduce(0.0,Double::sum);


        return VentaDTO.builder()
                .id(v.getId())
                .fecha(v.getFecha())
                .idSucursal(v.getSucursal().getId())
                .estado(v.getEstado())
                .detalle(detalle)
                .total(total)
                .build();

    }

}
