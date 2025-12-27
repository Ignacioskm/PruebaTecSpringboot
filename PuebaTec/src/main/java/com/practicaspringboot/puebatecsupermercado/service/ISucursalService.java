package com.practicaspringboot.puebatecsupermercado.service;

import com.practicaspringboot.puebatecsupermercado.dto.SucursalDTO;
import com.practicaspringboot.puebatecsupermercado.model.Sucursal;

import java.util.List;

public interface ISucursalService {

    List<SucursalDTO> traerSucursales();

    SucursalDTO crearSucursal(SucursalDTO sucursalDTO);

    SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDTO);

    void eliminarSucursal(Long id);
}
