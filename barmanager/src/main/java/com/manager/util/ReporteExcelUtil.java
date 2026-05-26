package com.manager.util;

import com.manager.Bar;
import com.manager.Producto;
import com.manager.Usuario;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.util.List;

/**
 * Utilidad para generar reportes en Excel de la base de datos de Barmanager.
 */
public class ReporteExcelUtil {

    public static void generarReporte(List<Bar> bares, List<Usuario> usuarios, List<Producto> productos) {
        try (Workbook workbook = new XSSFWorkbook()) {

            // --- HOJA: BARES ---
            Sheet sheetBares = workbook.createSheet("Bares");
            Row rowHeaderBares = sheetBares.createRow(0);
            rowHeaderBares.createCell(0).setCellValue("ID");
            rowHeaderBares.createCell(1).setCellValue("Nombre");
            rowHeaderBares.createCell(2).setCellValue("Dirección");
            rowHeaderBares.createCell(3).setCellValue("Teléfono");

            int rowNum = 1;
            for (Bar bar : bares) {
                Row row = sheetBares.createRow(rowNum++);
                row.createCell(0).setCellValue(bar.getIdBar());
                row.createCell(1).setCellValue(bar.getNombre());
                row.createCell(2).setCellValue(bar.getDireccion());
                row.createCell(3).setCellValue(bar.getTelefono());
            }

            // --- HOJA: USUARIOS ---
            Sheet sheetUsuarios = workbook.createSheet("Usuarios");
            Row rowHeaderUsuarios = sheetUsuarios.createRow(0);
            rowHeaderUsuarios.createCell(0).setCellValue("ID");
            rowHeaderUsuarios.createCell(1).setCellValue("Nombre");
            rowHeaderUsuarios.createCell(2).setCellValue("Correo");
            rowHeaderUsuarios.createCell(3).setCellValue("Rol");
            rowHeaderUsuarios.createCell(4).setCellValue("Bar");

            rowNum = 1;
            for (Usuario u : usuarios) {
                Row row = sheetUsuarios.createRow(rowNum++);
                row.createCell(0).setCellValue(u.getIdUsuario());
                row.createCell(1).setCellValue(u.getNombre());
                row.createCell(2).setCellValue(u.getCorreo());
                row.createCell(3).setCellValue(u.getRol());
                row.createCell(4).setCellValue(u.getBar() != null ? u.getBar().getNombre() : "N/A");
            }

            // --- HOJA: PRODUCTOS ---
            Sheet sheetProductos = workbook.createSheet("Productos");
            Row rowHeaderProductos = sheetProductos.createRow(0);
            rowHeaderProductos.createCell(0).setCellValue("ID");
            rowHeaderProductos.createCell(1).setCellValue("Nombre");
            rowHeaderProductos.createCell(2).setCellValue("Precio");
            rowHeaderProductos.createCell(3).setCellValue("Stock");
            rowHeaderProductos.createCell(4).setCellValue("Bar");

            rowNum = 1;
            for (Producto p : productos) {
                Row row = sheetProductos.createRow(rowNum++);
                row.createCell(0).setCellValue(p.getIdProducto());
                row.createCell(1).setCellValue(p.getNombre());
                row.createCell(2).setCellValue(p.getPrecio() != null ? p.getPrecio().doubleValue() : 0.0);
                row.createCell(3).setCellValue(p.getStock() != null ? p.getStock() : 0);
                row.createCell(4).setCellValue(p.getBar() != null ? p.getBar().getNombre() : "N/A");
            }

            // Ajustar el ancho de las columnas
            for(int i = 0; i < 5; i++) {
                sheetBares.autoSizeColumn(i);
                sheetUsuarios.autoSizeColumn(i);
                sheetProductos.autoSizeColumn(i);
            }

            // Guardar el archivo
            String filename = "reporte_barmanager.xlsx";
            try (FileOutputStream out = new FileOutputStream(filename)) {
                workbook.write(out);
            }
            System.out.println("----------------------------------------");
            System.out.println("¡Reporte generado exitosamente en la raíz del proyecto!");
            System.out.println("Archivo: " + filename);
            System.out.println("----------------------------------------");

        } catch (Exception e) {
            System.err.println("Error al generar el reporte Excel: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
