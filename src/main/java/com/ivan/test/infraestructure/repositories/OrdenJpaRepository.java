package com.ivan.test.infraestructure.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ivan.test.infraestructure.entities.OrdenEntity;

public interface OrdenJpaRepository extends JpaRepository<OrdenEntity, Long> {
}
