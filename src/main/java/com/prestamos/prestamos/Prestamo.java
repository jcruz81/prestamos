package com.prestamos.prestamos;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Prestamo {

    @Id
    private String id;
    private double monto;
    private String clienteId;
    private LocalDate fecha;

    @Enumerated(EnumType.STRING)
    private EstadoPrestamo estado;

    public Prestamo() {}

    public Prestamo(String id, double monto, String clienteId, LocalDate fecha, EstadoPrestamo estado) {
        this.id = id;
        this.monto = monto;
        this.clienteId = clienteId;
        this.fecha = fecha;
        this.estado = estado;
    }

    // Getters y Setters
    public String getId() { return id; }
    public double getMonto() { return monto; }
    public String getClienteId() { return clienteId; }
    public LocalDate getFecha() { return fecha; }
    public EstadoPrestamo getEstado() { return estado; }

    public void setId(String id) { this.id = id; }
    public void setMonto(double monto) { this.monto = monto; }
    public void setClienteId(String clienteId) { this.clienteId = clienteId; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public void setEstado(EstadoPrestamo estado) { this.estado = estado; }
}

