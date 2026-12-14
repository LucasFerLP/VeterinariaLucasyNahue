package com.veterinaria.dto;

import java.time.LocalDate;

/** Transfer Object de Mascota: solo datos, sin logica de negocio. */
public class MascotaDTO {
    private int id;
    private String nombre;
    private String especie;
    private LocalDate fechaNacimiento;
    private double peso;
    private boolean disponible;

    public MascotaDTO() {
    }

    public MascotaDTO(int id, String nombre, String especie, LocalDate fechaNacimiento, double peso, boolean disponible) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
        this.disponible = disponible;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}
