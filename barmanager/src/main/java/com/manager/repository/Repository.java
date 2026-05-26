package com.manager.repository;

import java.util.List;

/**
 * Interfaz genérica que define el contrato básico para cualquier repositorio.
 * Utiliza Generics <T> para adaptarse a cualquier entidad (Bar, Usuario, etc.).
 */
public interface Repository<T> {
    
    /**
     * Obtiene todos los registros de la entidad.
     */
    List<T> listar();

    /**
     * Busca un registro por su identificador único.
     */
    T porId(Long id);

    /**
     * Guarda o actualiza un registro en la base de datos.
     */
    void guardar(T t);

    /**
     * Elimina un registro de la base de datos por su ID.
     */
    void eliminar(Long id);
}
