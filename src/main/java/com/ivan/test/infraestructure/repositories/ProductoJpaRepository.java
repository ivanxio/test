package com.ivan.test.infraestructure.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ivan.test.infraestructure.entities.ProductoEntity;

public interface ProductoJpaRepository extends JpaRepository<ProductoEntity, Long> {

    List<ProductoEntity> findByCodigo(String codigo);
}
