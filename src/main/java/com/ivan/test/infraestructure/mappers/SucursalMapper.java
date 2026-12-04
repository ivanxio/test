package com.ivan.test.infraestructure.mappers;

import com.ivan.test.domain.entities.Sucursal;
import com.ivan.test.infraestructure.entities.SucursalEntity;

public final class SucursalMapper {

    private SucursalMapper() {
    }

    public static Sucursal toDomain(SucursalEntity entity) {
        if (null == entity) {
            return null;
        }
        final Sucursal sucursal = new Sucursal();
        sucursal.setSucursalId(entity.getSucursalId());
        sucursal.setNombre(entity.getNombre());
        return sucursal;
    }

    public static SucursalEntity toEntity(Sucursal sucursal) {
        final SucursalEntity entity = new SucursalEntity();
        entity.setSucursalId(sucursal.getSucursalId());
        entity.setNombre(sucursal.getNombre());
        return entity;
    }
}
