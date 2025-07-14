package com.veterinaria.model;

import java.time.LocalDateTime;

public class RegistroAdopcion {
    private final Mascota mascota;
    private final Adoptante adoptante;
    private final Empleado empleado;
    private final LocalDateTime fechaAdopcion;

    public RegistroAdopcion(Mascota mascota, Adoptante adoptante, Empleado empleado) {
        this.mascota = mascota;
        this.adoptante = adoptante;
        this.empleado = empleado;
        this.fechaAdopcion = LocalDateTime.now();
    }

    public Mascota getMascota() {
        return mascota;
    }

    public Adoptante getAdoptante() {
        return adoptante;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public LocalDateTime getFechaAdopcion() {
        return fechaAdopcion;
    }
} 