package com.manager.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Clase de utilidad para gestionar la conexión con JPA/Hibernate.
 * Implementa el patrón Singleton para asegurar que solo exista una instancia de EntityManagerFactory,
 * optimizando así el uso de recursos.
 */
public class JpaUtil {

    // Instancia única de la factoría de manejadores de entidades
    private static final EntityManagerFactory emf = buildEntityManagerFactory();

    /**
     * Método interno para inicializar la factoría.
     * Se conecta a la unidad de persistencia definida en persistence.xml.
     */
    private static EntityManagerFactory buildEntityManagerFactory() {
        try {
            // "miUnidadPersistencia" debe coincidir con el nombre en persistence.xml
            return Persistence.createEntityManagerFactory("miUnidadPersistencia");
        } catch (Throwable ex) {
            System.err.println("Error crítico al iniciar Hibernate: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    /**
     * Obtiene un nuevo EntityManager para realizar operaciones en la base de datos.
     * El EntityManager es ligero y se debe crear uno por cada hilo/sesión.
     */
    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    /**
     * Cierra la factoría al finalizar la aplicación para liberar recursos.
     */
    public static void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
