package com.practicaspringboot.puebatecsupermercado.service;

import com.practicaspringboot.puebatecsupermercado.dto.ProductoDTO;
import com.practicaspringboot.puebatecsupermercado.exception.NotFoundException;
import com.practicaspringboot.puebatecsupermercado.mapper.Mapper;
import com.practicaspringboot.puebatecsupermercado.model.Producto;
import com.practicaspringboot.puebatecsupermercado.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService implements IProductoService{

    @Autowired
    private ProductoRepository repo;

    @Override
    public List<ProductoDTO> traerProductos() {
        return repo.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public ProductoDTO crearProducto(ProductoDTO productoDTO) {
        Producto prod = Producto.builder()
                .nombre(productoDTO.getNombre())
                .categoria(productoDTO.getCategoria())
                .precio(productoDTO.getPrecio())
                .cantidad(productoDTO.getCantidad())
                .build();

        return Mapper.toDTO(repo.save(prod));
    }

    @Override
    public ProductoDTO actualizarProducto(Long id, ProductoDTO productoDTO) {
        //Verificamos si existe el producto
        Producto prod = repo.findById(id)
        .orElseThrow(() -> new NotFoundException("Producto no encontrado"));

        prod.setNombre(productoDTO.getNombre());
        prod.setCategoria(productoDTO.getCategoria());
        prod.setNombre(productoDTO.getNombre());
        prod.setPrecio(productoDTO.getPrecio());

        return Mapper.toDTO(repo.save(prod));
    }

    @Override
    public void eliminarProducto(Long id) {
        if(!repo.existsById(id)){
            throw new NotFoundException("Producto no encontrado para eliminar");
        }

        repo.deleteById(id);


    }
}
