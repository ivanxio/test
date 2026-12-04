package com.ivan.test.application.usecases;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ivan.test.application.dto.ActualizarPrecioProductoDto;
import com.ivan.test.domain.entities.Producto;
import com.ivan.test.domain.repositories.ProductoRepository;

@Service 
public class ActualizarPrecioProducto {

    private ProductoRepository productoRepository;


    public ActualizarPrecioProducto(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }


    @Transactional
    public Long execute (ActualizarPrecioProductoDto actualizarPrecioProducto){
        
        final List<Producto> productos = productoRepository.findByCodigo(actualizarPrecioProducto.getCodigo());
        
        if (productos.isEmpty()) {
            throw new RuntimeException("Producto no encontrado");
        } 

        for (Producto producto : productos) {
            producto.setPrecio(actualizarPrecioProducto.getPrecio());
        }

        productoRepository.saveAll(productos);

        return (long) productos.size();
    }
    
}
