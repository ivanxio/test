package com.ivan.test.domain.repositories;

import java.util.Optional;

import com.ivan.test.domain.entities.Orden;

public interface OrdenRepository {

    Orden save(Orden orden);

    Optional<Orden> findById(Long ordenId);
}
