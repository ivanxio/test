package com.ivan.test.infraestructure.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ivan.test.application.dto.CrearOrdenDto;
import com.ivan.test.application.dto.ObtenerOrdenDto;
import com.ivan.test.application.usecases.BuscarOrden;
import com.ivan.test.application.usecases.CrearOrden;

@RestController 
@RequestMapping("/orden")
public class OrdenController {
    

    private BuscarOrden buscarOrden;
    private CrearOrden crearOrden;

    public OrdenController (BuscarOrden buscarOrden, CrearOrden crearOrden) {
        this.buscarOrden = buscarOrden;
        this.crearOrden = crearOrden;
    }

    @GetMapping 
    public ResponseEntity<ObtenerOrdenDto> buscarOrden(@RequestParam Long ordenId) {

        final ObtenerOrdenDto orden = buscarOrden.execute(ordenId);

        if (null == orden) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(null);
        } 
        
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(orden);
    }


    @PostMapping 
    public ResponseEntity<Long> crearOrden(@RequestParam String sucursal,
            @RequestBody List<CrearOrdenDto> crearOrdenDto) {

        final Long ordenId;
        try {
            ordenId = crearOrden.execute(sucursal, crearOrdenDto);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
        
        return ResponseEntity.status(HttpStatus.CREATED).body(ordenId);
    }

}
