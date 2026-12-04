package com.ivan.test.infraestructure.mappers;

import com.ivan.test.domain.entities.Orden;
import com.ivan.test.infraestructure.entities.OrdenEntity;

public final class OrdenMapper {

    private OrdenMapper() {
    }

    public static Orden toDomain(OrdenEntity entity) {
        final Orden orden = new Orden(entity.getNombre(), entity.getTotal());
        orden.setOrdenId(entity.getOrdenId());
        orden.setFecha(entity.getFecha());
        orden.setSucursal(SucursalMapper.toDomain(entity.getSucursal()));
        entity.getProductos().forEach(producto -> orden.agregarProducto(ProductoMapper.toDomain(producto)));
        return orden;
    }
}
