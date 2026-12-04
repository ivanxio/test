package com.ivan.test.domain.repositories;

import java.util.Optional;

import com.ivan.test.domain.entities.Sucursal;

public interface SucursalRepository {

    Sucursal save(Sucursal sucursal);

    Optional<Sucursal> findFirstByNombre(String nombre);
}
