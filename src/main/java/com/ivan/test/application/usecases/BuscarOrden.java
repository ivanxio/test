package com.ivan.test.application.usecases;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ivan.test.application.dto.ObtenerOrdenDto;
import com.ivan.test.application.dto.ProductoOrdenDto;
import com.ivan.test.domain.entities.Orden;
import com.ivan.test.domain.repositories.OrdenRepository;

@Service
public class BuscarOrden {

    private OrdenRepository ordenRepository;
    

    public BuscarOrden(OrdenRepository ordenRepository) {
        this.ordenRepository = ordenRepository;
    }

    @Transactional(readOnly = true)
    public ObtenerOrdenDto execute(Long ordenId) {

        final Orden orden = ordenRepository.findById(ordenId).orElse(null);

        if (null == orden) {
            return null;
        }

        final List<ProductoOrdenDto> productos = orden.getProductos().stream()
            .map(producto -> new ProductoOrdenDto(
                producto.getCodigo(),
                producto.getDescripcion(),
                producto.getPrecio()))
            .toList();

        return new ObtenerOrdenDto(
            orden.getOrdenId(), 
            orden.getNombre(),
            orden.getFecha(),
            null == orden.getSucursal() ? null : orden.getSucursal().getNombre(),
            orden.getTotal(),
            productos);
        
    }
}
