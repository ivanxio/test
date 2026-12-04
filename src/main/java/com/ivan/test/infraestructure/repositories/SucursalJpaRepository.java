package com.ivan.test.infraestructure.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ivan.test.infraestructure.entities.SucursalEntity;

public interface SucursalJpaRepository extends JpaRepository<SucursalEntity, Long> {

    Optional<SucursalEntity> findFirstByNombre(String nombre);
}
