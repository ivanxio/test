package com.ivan.test.domain.repositories;

import java.util.List;

import com.ivan.test.domain.entities.Producto;

public interface ProductoRepository {

    List<Producto> findByCodigo(String codigo);

    List<Producto> saveAll(List<Producto> productos);
}
