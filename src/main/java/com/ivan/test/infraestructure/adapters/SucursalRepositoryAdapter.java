package com.ivan.test.infraestructure.adapters;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.ivan.test.domain.entities.Sucursal;
import com.ivan.test.domain.repositories.SucursalRepository;
import com.ivan.test.infraestructure.mappers.SucursalMapper;
import com.ivan.test.infraestructure.repositories.SucursalJpaRepository;

@Repository
public class SucursalRepositoryAdapter implements SucursalRepository {

    private final SucursalJpaRepository sucursalJpaRepository;

    public SucursalRepositoryAdapter(SucursalJpaRepository sucursalJpaRepository) {
        this.sucursalJpaRepository = sucursalJpaRepository;
    }

    @Override
    public Sucursal save(Sucursal sucursal) {
        return SucursalMapper.toDomain(sucursalJpaRepository.save(SucursalMapper.toEntity(sucursal)));
    }

    @Override
    public Optional<Sucursal> findFirstByNombre(String nombre) {
        return sucursalJpaRepository.findFirstByNombre(nombre).map(SucursalMapper::toDomain);
    }
}
