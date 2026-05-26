package com.manager.repository;

import jakarta.persistence.EntityManager;
import java.util.List;

/**
 * Clase abstracta que proporciona una implementación base para los repositorios.
 * Implementa la lógica común de manejo de transacciones y EntityManager.
 */
public abstract class AbstractRepository<T> implements Repository<T> {

    protected EntityManager em;
    private Class<T> entityClass;

    /**
     * Constructor que recibe el EntityManager y el tipo de clase de la entidad.
     */
    public AbstractRepository(EntityManager em, Class<T> entityClass) {
        this.em = em;
        this.entityClass = entityClass;
    }

    @Override
    public List<T> listar() {
        // Consulta dinámica basada en el nombre de la clase de la entidad
        return em.createQuery("from " + entityClass.getSimpleName(), entityClass).getResultList();
    }

    @Override
    public T porId(Long id) {
        return em.find(entityClass, id);
    }

    @Override
    public void guardar(T t) {
        try {
            em.getTransaction().begin();
            // merge() funciona tanto para insertar como para actualizar
            em.merge(t);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al guardar la entidad: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(Long id) {
        try {
            em.getTransaction().begin();
            T entity = porId(id);
            if (entity != null) {
                em.remove(entity);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error al eliminar la entidad: " + e.getMessage(), e);
        }
    }
}
