package com.practicaspringboot.puebatecsupermercado.service;

import com.practicaspringboot.puebatecsupermercado.dto.DetalleVentaDTO;
import com.practicaspringboot.puebatecsupermercado.dto.VentaDTO;
import com.practicaspringboot.puebatecsupermercado.exception.NotFoundException;
import com.practicaspringboot.puebatecsupermercado.mapper.Mapper;
import com.practicaspringboot.puebatecsupermercado.model.DetalleVenta;
import com.practicaspringboot.puebatecsupermercado.model.Producto;
import com.practicaspringboot.puebatecsupermercado.model.Sucursal;
import com.practicaspringboot.puebatecsupermercado.model.Venta;
import com.practicaspringboot.puebatecsupermercado.repository.ProductoRepository;
import com.practicaspringboot.puebatecsupermercado.repository.SucursalRepository;
import com.practicaspringboot.puebatecsupermercado.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VentaService implements IVentaService{
    @Autowired
    private VentaRepository ventaRepo;

    @Autowired
    private ProductoRepository productoRepo;

    @Autowired
    private SucursalRepository sucursalRepo;

    @Override
    public List<VentaDTO> traerVentas() {

        List<Venta> ventas = ventaRepo.findAll();
        List<VentaDTO> ventasDTO = new ArrayList<>();

        VentaDTO dto;
        for (Venta v : ventas){
            dto = Mapper.toDTO(v);
            ventasDTO.add(dto);
        }
        return ventasDTO;
    }

    @Override
    public VentaDTO crearVenta(VentaDTO ventaDTO) {
        if(ventaDTO == null) throw new NotFoundException("VentaDTO es null");
        if(ventaDTO.getIdSucursal()== null) throw new NotFoundException("Debe indicar la sucursal");
        if(ventaDTO.getDetalle() == null || ventaDTO.getDetalle().isEmpty()) throw new NotFoundException("Debe incluir almenos un producto");

        // buscamos la sucursal
        Sucursal suc = sucursalRepo.findById(ventaDTO.getIdSucursal()).orElse(null);
        if(suc == null){
            throw new NotFoundException("Sucursal no encontrada");
        }
        //Crear la venta
        Venta venta = new Venta();
        venta.setFecha(ventaDTO.getFecha());
        venta.setEstado(ventaDTO.getEstado());
        venta.setSucursal(suc);
        venta.setTotal(ventaDTO.getTotal());

        // Lista de detalles (productos)
        List<DetalleVenta> detalles = new ArrayList<>();

        for(DetalleVentaDTO detDTO : ventaDTO.getDetalle()) {
            Producto p = productoRepo.findByNombre(detDTO.getNombreProd()).orElse(null);

            if( p == null){
                throw new NotFoundException("Producto no encontrado: " + detDTO.getNombreProd());}

            // Crear el detalle

            DetalleVenta detalleVenta = new DetalleVenta();

            detalleVenta.setProd(p);
            detalleVenta.setPrecio(detDTO.getPrecio());
            detalleVenta.setCantProd(detDTO.getCantProd());
            detalleVenta.setVenta(venta);

            detalles.add(detalleVenta);
        }

        //Seteamos la lista de detalle a la venta
        venta.setDetalle(detalles);

        //Guardamos en la bd
        ventaRepo.save(venta);

        //Mapeo para la salida
        return Mapper.toDTO(venta);
    }

    @Override
    public VentaDTO actualizarVenta(Long id, VentaDTO ventaDTO) {
        // Buscar si la venta existe
        Venta v = ventaRepo.findById(id).orElse(null);
        if(v == null) throw new NotFoundException("Venta no encontrada");

        if(ventaDTO.getFecha() != null) {
            v.setFecha(ventaDTO.getFecha());
        }

        if(ventaDTO.getEstado() != null){
            v.setEstado(ventaDTO.getEstado());
        }

        if(ventaDTO.getTotal() != null){
            v.setTotal(ventaDTO.getTotal());
        }

        if(ventaDTO.getIdSucursal() != null){
            Sucursal suc = sucursalRepo.findById(ventaDTO.getIdSucursal()).orElse(null);

            if(suc == null) throw  new NotFoundException("Sucursal no encontrada");
            v.setSucursal(suc);

        }

        ventaRepo.save(v);

        return Mapper.toDTO(v);

    }

    @Override
    public void eliminarVenta(Long id) {
            Venta v = ventaRepo.findById(id).orElse(null);
            if(v == null) throw new NotFoundException("Venta no encontrada");

            ventaRepo.delete(v);
    }
}
