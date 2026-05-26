package com.manager.repository;

import com.manager.Bar;
import jakarta.persistence.EntityManager;

/**
 * Repositorio concreto para la entidad Bar.
 * Hereda todas las funciones CRUD básicas de AbstractRepository.
 */
public class BarRepository extends AbstractRepository<Bar> {

    public BarRepository(EntityManager em) {
        super(em, Bar.class);
    }
    
    // Aquí puedes añadir métodos específicos si fuera necesario, 
    // como buscar por nombre o dirección.
}
