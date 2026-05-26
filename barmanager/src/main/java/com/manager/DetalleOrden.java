package com.manager;

import jakarta.persistence.*;
import java.math.BigDecimal;

/**
 * Entidad que representa la tabla 'DetalleOrden' en la base de datos.
 */
@Entity
@Table(name = "DetalleOrden")
public class DetalleOrden {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdDetalle")
    private Long idDetalle;

    @ManyToOne
    @JoinColumn(name = "IdOrden", nullable = false)
    private Orden orden;

    @ManyToOne
    @JoinColumn(name = "IdProducto", nullable = false)
    private Producto producto;

    @Column(name = "Cantidad", nullable = false)
    private Integer cantidad;

    @Column(name = "PrecioUnitario", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitario;

    // Subtotal puede ser calculado en Java para mayor flexibilidad
    @Transient // No se guarda directamente en la DB si es una columna calculada (AS) en SQL
    private BigDecimal subtotal;

    // Constructor vacío
    public DetalleOrden() {}

    // Método para calcular el subtotal al vuelo
    public BigDecimal getSubtotal() {
        if (cantidad != null && precioUnitario != null) {
            return precioUnitario.multiply(new BigDecimal(cantidad));
        }
        return BigDecimal.ZERO;
    }

    // Getters y Setters
    public Long getIdDetalle() { return idDetalle; }
    public void setIdDetalle(Long idDetalle) { this.idDetalle = idDetalle; }

    public Orden getOrden() { return orden; }
    public void setOrden(Orden orden) { this.orden = orden; }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }

    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }

    public BigDecimal getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(BigDecimal precioUnitario) { this.precioUnitario = precioUnitario; }
}
