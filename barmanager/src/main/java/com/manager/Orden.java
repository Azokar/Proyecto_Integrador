package com.manager;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad que representa la tabla 'Ordenes' en la base de datos.
 */
@Entity
@Table(name = "Ordenes")
public class Orden {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdOrden")
    private Long idOrden;

    @ManyToOne
    @JoinColumn(name = "IdBar", nullable = false)
    private Bar bar;

    @ManyToOne
    @JoinColumn(name = "IdMesa", nullable = false)
    private Mesa mesa;

    @ManyToOne
    @JoinColumn(name = "IdMesero", nullable = false)
    private Usuario mesero;

    @Column(name = "FechaHora")
    private LocalDateTime fechaHora;

    @Column(name = "Estado", length = 20)
    private String estado = "Abierta"; // Abierta, Cerrada, Cancelada

    @Column(name = "Total", precision = 10, scale = 2)
    private BigDecimal total = BigDecimal.ZERO;

    // Constructor vacío
    public Orden() {}

    @PrePersist
    protected void onCreate() {
        this.fechaHora = LocalDateTime.now();
    }

    // Getters y Setters
    public Long getIdOrden() { return idOrden; }
    public void setIdOrden(Long idOrden) { this.idOrden = idOrden; }

    public Bar getBar() { return bar; }
    public void setBar(Bar bar) { this.bar = bar; }

    public Mesa getMesa() { return mesa; }
    public void setMesa(Mesa mesa) { this.mesa = mesa; }

    public Usuario getMesero() { return mesero; }
    public void setMesero(Usuario mesero) { this.mesero = mesero; }

    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
}
