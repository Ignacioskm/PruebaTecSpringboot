package com.practicaspringboot.puebatecsupermercado.controller;

import com.practicaspringboot.puebatecsupermercado.dto.VentaDTO;
import com.practicaspringboot.puebatecsupermercado.service.IVentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    @Autowired
    private IVentaService ventaService;

    @GetMapping
    public ResponseEntity<List<VentaDTO>> traerVentas(){
        return ResponseEntity.ok(ventaService.traerVentas());
    }

    @PutMapping("/{id}")
    public ResponseEntity<VentaDTO> actualizarVenta(@PathVariable Long id, @RequestBody VentaDTO ventaDTO){
        //Actualiza fecha, estado ,idSucursal y remplaza el detalle

        return ResponseEntity.ok(ventaService.actualizarVenta(id,ventaDTO));
    }


    @PostMapping
    public ResponseEntity<VentaDTO> crearVenta(@RequestBody VentaDTO ventaDTO){
        VentaDTO ventaCreada = ventaService.crearVenta(ventaDTO);
        return ResponseEntity.created(URI.create("/api/ventas" + ventaCreada.getId())).body(ventaCreada);
    }

    @DeleteMapping
    public ResponseEntity<Void> eliminarVenta(@PathVariable Long id) {
        ventaService.eliminarVenta(id);
        return ResponseEntity.noContent().build();

    }
}
