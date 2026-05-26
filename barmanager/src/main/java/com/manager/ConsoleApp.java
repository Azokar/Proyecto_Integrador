package com.manager;

import com.manager.repository.*;
import com.manager.util.JpaUtil;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

/**
 * Aplicación de consola interactiva para la gestión del sistema Barmanager.
 */
public class ConsoleApp {

    private static Scanner scanner = new Scanner(System.in);
    private static EntityManager em = JpaUtil.getEntityManager();

    // Inicialización de repositorios
    private static BarRepository barRepo = new BarRepository(em);
    private static UsuarioRepository userRepo = new UsuarioRepository(em);
    private static ProductoRepository productoRepo = new ProductoRepository(em);

    public static void main(String[] args) {
        int opcion = -1;

        System.out.println("========================================");
        System.out.println("   BIENVENIDO A BARMANAGER CLOUD    ");
        System.out.println("========================================");

        while (opcion != 0) {
            mostrarMenuPrincipal();
            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    gestionarBares();
                    break;
                case 2:
                    gestionarUsuarios();
                    break;
                case 3:
                    gestionarProductos();
                    break;
                case 4:
                    generarReporteExcel();
                    break;
                case 0:
                    System.out.println("Cerrando sistema... ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }

        JpaUtil.close();
        scanner.close();
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1. Gestionar Bares");
        System.out.println("2. Gestionar Usuarios");
        System.out.println("3. Gestionar Productos");
        System.out.println("4. Generar Reporte de Base de Datos (Excel)");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    // --- GESTIÓN DE BARES ---
    private static void gestionarBares() {
        System.out.println("\n--- GESTIÓN DE BARES ---");
        System.out.println("1. Registrar nuevo Bar");
        System.out.println("2. Listar todos los Bares");
        System.out.print("Opción: ");
        int subOpcion = leerEntero();

        if (subOpcion == 1) {
            System.out.print("Nombre del Bar: ");
            String nombre = scanner.nextLine();
            System.out.print("Dirección: ");
            String direccion = scanner.nextLine();
            System.out.print("Teléfono: ");
            String telefono = scanner.nextLine();

            Bar bar = new Bar(nombre, direccion, telefono);
            barRepo.guardar(bar);
            System.out.println("¡Bar guardado con éxito! ID: " + bar.getIdBar());
        } else if (subOpcion == 2) {
            listarBares();
        }
    }

    // --- GESTIÓN DE USUARIOS ---
    private static void gestionarUsuarios() {
        System.out.println("\n--- GESTIÓN DE USUARIOS ---");
        System.out.println("1. Registrar nuevo Usuario");
        System.out.println("2. Listar todos los Usuarios");
        System.out.print("Opción: ");
        int subOpcion = leerEntero();

        if (subOpcion == 1) {
            listarBares();
            System.out.print("Ingrese el ID del Bar al que pertenece el usuario: ");
            Long idBar = (long) leerEntero();
            Bar bar = barRepo.porId(idBar);

            if (bar != null) {
                System.out.print("Nombre completo: ");
                String nombre = scanner.nextLine();
                System.out.print("Correo electrónico: ");
                String correo = scanner.nextLine();
                System.out.print("Contraseña: ");
                String pass = scanner.nextLine();
                System.out.print("Rol (Admin/Mesero/Cajero): ");
                String rol = scanner.nextLine();

                Usuario user = new Usuario();
                user.setBar(bar);
                user.setNombre(nombre);
                user.setCorreo(correo);
                user.setPasswordHash(pass);
                user.setRol(rol);

                userRepo.guardar(user);
                System.out.println("¡Usuario registrado con éxito!");
            } else {
                System.out.println("Error: El Bar no existe.");
            }
        } else if (subOpcion == 2) {
            List<Usuario> usuarios = userRepo.listar();
            System.out.println("\nID | Nombre | Correo | Bar");
            for (Usuario u : usuarios) {
                System.out.println(u.getIdUsuario() + " | " + u.getNombre() + " | " + u.getCorreo() + " | "
                        + u.getBar().getNombre());
            }
        }
    }

    // --- GESTIÓN DE PRODUCTOS ---
    private static void gestionarProductos() {
        System.out.println("\n--- GESTIÓN DE PRODUCTOS ---");
        System.out.println("1. Registrar nuevo Producto");
        System.out.print("Opción: ");
        int subOpcion = leerEntero();

        if (subOpcion == 1) {
            listarBares();
            System.out.print("ID del Bar: ");
            Long idBar = (long) leerEntero();
            Bar bar = barRepo.porId(idBar);

            if (bar != null) {
                System.out.print("Nombre del Producto: ");
                String nombre = scanner.nextLine();
                System.out.print("Precio: ");
                BigDecimal precio = new BigDecimal(scanner.nextLine());
                System.out.print("Stock inicial: ");
                int stock = leerEntero();

                Producto p = new Producto();
                p.setBar(bar);
                p.setNombre(nombre);
                p.setPrecio(precio);
                p.setStock(stock);

                productoRepo.guardar(p);
                System.out.println("¡Producto guardado!");
            }
        }
    }

    // --- REPORTE ---
    private static void generarReporteExcel() {
        System.out.println("\n--- GENERANDO REPORTE EXCEL ---");
        System.out.println("Recopilando datos de la base de datos...");

        List<Bar> bares = barRepo.listar();
        List<Usuario> usuarios = userRepo.listar();
        List<Producto> productos = productoRepo.listar();

        com.manager.util.ReporteExcelUtil.generarReporte(bares, usuarios, productos);
    }

    // --- UTILIDADES ---
    private static void listarBares() {
        List<Bar> bares = barRepo.listar();
        System.out.println("\n--- LISTADO DE BARES ---");
        System.out.println("ID | Nombre | Dirección");
        for (Bar b : bares) {
            System.out.println(b.getIdBar() + " | " + b.getNombre() + " | " + b.getDireccion());
        }
    }

    private static int leerEntero() {
        try {
            int num = Integer.parseInt(scanner.nextLine());
            return num;
        } catch (Exception e) {
            return -1;
        }
    }
}
