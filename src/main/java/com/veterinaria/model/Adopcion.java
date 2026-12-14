package com.veterinaria.model;

import java.time.LocalDate;

/**
 * Entidad Adopcion: vincula (asociacion) un empleado, un adoptante y una mascota
 * que existen de forma independiente a la adopcion.
 */
public class Adopcion {
    private int id;
    private LocalDate fecha;
    private Empleado empleado;
    private Adoptante adoptante;
    private Mascota mascota;

    public Adopcion(Empleado empleado, Adoptante adoptante, Mascota mascota, LocalDate fecha) {
        this.empleado = empleado;
        this.adoptante = adoptante;
        this.mascota = mascota;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public Adoptante getAdoptante() {
        return adoptante;
    }

    public void setAdoptante(Adoptante adoptante) {
        this.adoptante = adoptante;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }
}
