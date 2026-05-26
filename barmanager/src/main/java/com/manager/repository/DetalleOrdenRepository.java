package com.manager.repository;

import com.manager.DetalleOrden;
import jakarta.persistence.EntityManager;

/**
 * Repositorio concreto para la entidad DetalleOrden.
 */
public class DetalleOrdenRepository extends AbstractRepository<DetalleOrden> {

    public DetalleOrdenRepository(EntityManager em) {
        super(em, DetalleOrden.class);
    }
}
