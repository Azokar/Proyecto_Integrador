package com.manager.repository;

import com.manager.Mesa;
import jakarta.persistence.EntityManager;

/**
 * Repositorio concreto para la entidad Mesa.
 */
public class MesaRepository extends AbstractRepository<Mesa> {

    public MesaRepository(EntityManager em) {
        super(em, Mesa.class);
    }
}
