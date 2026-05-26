package com.manager.repository;

import com.manager.Producto;
import jakarta.persistence.EntityManager;

/**
 * Repositorio concreto para la entidad Producto.
 */
public class ProductoRepository extends AbstractRepository<Producto> {

    public ProductoRepository(EntityManager em) {
        super(em, Producto.class);
    }
}
