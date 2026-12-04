package com.ivan.test.application.usecases;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ivan.test.application.dto.CrearOrdenDto;
import com.ivan.test.domain.entities.Orden;
import com.ivan.test.domain.entities.Producto;
import com.ivan.test.domain.entities.Sucursal;
import com.ivan.test.domain.repositories.OrdenRepository;
import com.ivan.test.domain.repositories.SucursalRepository;

@Service 
public class CrearOrden {

    private OrdenRepository ordenRepository;
    private SucursalRepository sucursalRepository;
    
    public CrearOrden(OrdenRepository ordenRepository, SucursalRepository sucursalRepository) {
        this.ordenRepository = ordenRepository;
        this.sucursalRepository = sucursalRepository;
    }

    @Transactional
    public Long execute(String nombreSucursal, List<CrearOrdenDto> crearOrden) {

        Double total = 0.0;
        for (CrearOrdenDto crearOrdenDto : crearOrden) {
            total += crearOrdenDto.getTotal();
        }

        final Sucursal sucursal = sucursalRepository.findFirstByNombre(nombreSucursal)
                .orElseGet(() -> {
                    final Sucursal nueva = new Sucursal();
                    nueva.setNombre(nombreSucursal);
                    return sucursalRepository.save(nueva);
                });

        final Orden orden = new Orden("Orden de Compra", total);
        orden.setFecha(LocalDate.now());
        orden.setSucursal(sucursal);

        for (CrearOrdenDto crearOrdenDto : crearOrden) {
            final Producto producto = new Producto();
            producto.setCodigo(crearOrdenDto.getCodigo());
            producto.setDescripcion(crearOrdenDto.getNombre());
            producto.setPrecio(crearOrdenDto.getTotal());
            orden.agregarProducto(producto);
        }

        final Orden ordenNueva =  ordenRepository.save(orden);

        return ordenNueva.getOrdenId();
    }

}
