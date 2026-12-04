package com.ivan.test.infraestructure.adapters;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.ivan.test.domain.entities.Orden;
import com.ivan.test.domain.repositories.OrdenRepository;
import com.ivan.test.infraestructure.entities.OrdenEntity;
import com.ivan.test.infraestructure.entities.ProductoEntity;
import com.ivan.test.infraestructure.mappers.OrdenMapper;
import com.ivan.test.infraestructure.mappers.ProductoMapper;
import com.ivan.test.infraestructure.repositories.OrdenJpaRepository;
import com.ivan.test.infraestructure.repositories.SucursalJpaRepository;

@Repository
public class OrdenRepositoryAdapter implements OrdenRepository {

    private final OrdenJpaRepository ordenJpaRepository;
    private final SucursalJpaRepository sucursalJpaRepository;

    public OrdenRepositoryAdapter(OrdenJpaRepository ordenJpaRepository, SucursalJpaRepository sucursalJpaRepository) {
        this.ordenJpaRepository = ordenJpaRepository;
        this.sucursalJpaRepository = sucursalJpaRepository;
    }

    /** Guarda una orden nueva junto con sus productos. */
    @Override
    public Orden save(Orden orden) {
        final OrdenEntity entity = new OrdenEntity();
        entity.setNombre(orden.getNombre());
        entity.setFecha(orden.getFecha());
        entity.setTotal(orden.getTotal());

        if (null != orden.getSucursal()) {
            entity.setSucursal(sucursalJpaRepository.getReferenceById(orden.getSucursal().getSucursalId()));
        }

        orden.getProductos().forEach(
                producto -> entity.agregarProducto(ProductoMapper.copy(producto, new ProductoEntity())));

        return OrdenMapper.toDomain(ordenJpaRepository.save(entity));
    }

    @Override
    public Optional<Orden> findById(Long ordenId) {
        return ordenJpaRepository.findById(ordenId).map(OrdenMapper::toDomain);
    }
}
