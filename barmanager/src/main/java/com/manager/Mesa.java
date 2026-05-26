package com.manager;

import jakarta.persistence.*;

/**
 * Entidad que representa la tabla 'Mesas' en la base de datos.
 */
@Entity
@Table(name = "Mesas", uniqueConstraints = {@UniqueConstraint(columnNames = {"IdBar", "Numero"})})
public class Mesa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdMesa")
    private Long idMesa;

    @ManyToOne
    @JoinColumn(name = "IdBar", nullable = false)
    private Bar bar;

    @Column(name = "Numero", nullable = false)
    private Integer numero;

    @Column(name = "Estado", length = 20)
    private String estado = "Libre"; // Libre, Ocupada

    @Column(name = "Capacidad", nullable = false)
    private Integer capacidad;

    // Constructor vacío
    public Mesa() {}

    // Getters y Setters
    public Long getIdMesa() { return idMesa; }
    public void setIdMesa(Long idMesa) { this.idMesa = idMesa; }

    public Bar getBar() { return bar; }
    public void setBar(Bar bar) { this.bar = bar; }

    public Integer getNumero() { return numero; }
    public void setNumero(Integer numero) { this.numero = numero; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Integer getCapacidad() { return capacidad; }
    public void setCapacidad(Integer capacidad) { this.capacidad = capacidad; }
}
