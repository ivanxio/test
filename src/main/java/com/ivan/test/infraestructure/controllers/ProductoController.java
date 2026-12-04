package com.ivan.test.infraestructure.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ivan.test.application.dto.ActualizarPrecioProductoDto;
import com.ivan.test.application.usecases.ActualizarPrecioProducto;

@RestController 
@RequestMapping ("/producto")
public class ProductoController {
    

    private ActualizarPrecioProducto actualizarPrecioProducto;

    public ProductoController(ActualizarPrecioProducto actualizarPrecioProducto) {
        this.actualizarPrecioProducto = actualizarPrecioProducto;
    }


    @PutMapping 
    public ResponseEntity<Long> actualizarPrecioProducto(@RequestBody ActualizarPrecioProductoDto actualizarPrecioProductoDto) {
        
        final Long productoId;
        try {
            productoId = actualizarPrecioProducto.execute(actualizarPrecioProductoDto);    
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
        
        return ResponseEntity.status(HttpStatus.OK).body(productoId);
    }

}
