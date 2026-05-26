package com.manager;

import com.manager.util.JpaUtil;
import jakarta.persistence.EntityManager;

/**
 * Clase principal de prueba para verificar la conexión con la base de datos
 * y la persistencia de datos usando Hibernate.
 */
public class Main {
    public static void main(String[] args) {
        // 1. Obtenemos el EntityManager desde nuestra utilidad
        EntityManager em = JpaUtil.getEntityManager();

        try {
            // 2. Iniciamos una transacción (necesario para escrituras)
            em.getTransaction().begin();

            // 3. Creamos un objeto de prueba
            Bar miBar = new Bar();
            miBar.setNombre("El Refugio del Programador");
            miBar.setDireccion("Calle Código 123");
            miBar.setTelefono("555-1234");
            miBar.setEstado(true);

            // 4. Persistimos el objeto en la base de datos
            System.out.println("Guardando bar...");
            em.persist(miBar);

            // 5. Confirmamos los cambios (COMMIT)
            em.getTransaction().commit();
            System.out.println("¡Bar guardado con éxito! ID generado: " + miBar.getIdBar());

        } catch (Exception e) {
            // En caso de error, deshacemos los cambios
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("Error durante la prueba de persistencia: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // 6. Cerramos el EntityManager y la factoría
            em.close();
            JpaUtil.close();
        }
    }
}