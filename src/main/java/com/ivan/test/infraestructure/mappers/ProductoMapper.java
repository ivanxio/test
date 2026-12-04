package com.ivan.test.infraestructure.mappers;

import com.ivan.test.domain.entities.Producto;
import com.ivan.test.infraestructure.entities.ProductoEntity;

public final class ProductoMapper {

    private ProductoMapper() {
    }

    public static Producto toDomain(ProductoEntity entity) {
        final Producto producto = new Producto();
        producto.setProductoId(entity.getProductoId());
        producto.setCodigo(entity.getCodigo());
        producto.setDescripcion(entity.getDescripcion());
        producto.setPrecio(entity.getPrecio());
        return producto;
    }

    public static ProductoEntity copy(Producto producto, ProductoEntity entity) {
        entity.setProductoId(producto.getProductoId());
        entity.setCodigo(producto.getCodigo());
        entity.setDescripcion(producto.getDescripcion());
        entity.setPrecio(producto.getPrecio());
        return entity;
    }
}
