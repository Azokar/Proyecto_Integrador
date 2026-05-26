package com.manager.repository;

import com.manager.Orden;
import jakarta.persistence.EntityManager;

/**
 * Repositorio concreto para la entidad Orden.
 */
public class OrdenRepository extends AbstractRepository<Orden> {

    public OrdenRepository(EntityManager em) {
        super(em, Orden.class);
    }
}
