package com.veterinaria.dto;

import java.time.LocalDate;

/** Transfer Object de Adopcion: agrupa los DTO de las entidades relacionadas. */
public class AdopcionDTO {
    private int id;
    private LocalDate fecha;
    private EmpleadoDTO empleado;
    private AdoptanteDTO adoptante;
    private MascotaDTO mascota;

    public AdopcionDTO() {
    }

    public AdopcionDTO(int id, LocalDate fecha, EmpleadoDTO empleado, AdoptanteDTO adoptante, MascotaDTO mascota) {
        this.id = id;
        this.fecha = fecha;
        this.empleado = empleado;
        this.adoptante = adoptante;
        this.mascota = mascota;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public EmpleadoDTO getEmpleado() { return empleado; }
    public void setEmpleado(EmpleadoDTO empleado) { this.empleado = empleado; }
    public AdoptanteDTO getAdoptante() { return adoptante; }
    public void setAdoptante(AdoptanteDTO adoptante) { this.adoptante = adoptante; }
    public MascotaDTO getMascota() { return mascota; }
    public void setMascota(MascotaDTO mascota) { this.mascota = mascota; }
}
