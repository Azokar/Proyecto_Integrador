package com.manager.repository;

import com.manager.Usuario;
import jakarta.persistence.EntityManager;

/**
 * Repositorio concreto para la entidad Usuario.
 */
public class UsuarioRepository extends AbstractRepository<Usuario> {

    public UsuarioRepository(EntityManager em) {
        super(em, Usuario.class);
    }
}
