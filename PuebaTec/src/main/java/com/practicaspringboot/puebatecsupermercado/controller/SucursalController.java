package com.practicaspringboot.puebatecsupermercado.controller;

import com.practicaspringboot.puebatecsupermercado.dto.SucursalDTO;
import com.practicaspringboot.puebatecsupermercado.service.ISucursalService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/sucursales")
public class SucursalController {
    @Autowired
    private ISucursalService sucursalService;

    @GetMapping
    public ResponseEntity<List<SucursalDTO>> traerSucursales(){
        return ResponseEntity.ok(sucursalService.traerSucursales());
    }

    @PostMapping
    public ResponseEntity<SucursalDTO> create(@RequestBody SucursalDTO sucursalDTO){
        SucursalDTO sucursalCreada = sucursalService.crearSucursal(sucursalDTO);

        return ResponseEntity.created(URI.create("/api/sucursales" + sucursalCreada.getId())).body(sucursalCreada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SucursalDTO> updateSucursal (@PathVariable Long id , @RequestBody SucursalDTO sucursalDTO){
        return ResponseEntity.ok(sucursalService.actualizarSucursal(id,sucursalDTO));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        sucursalService.eliminarSucursal(id);
        return ResponseEntity.noContent().build();
    }
}
