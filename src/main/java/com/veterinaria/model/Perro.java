package com.veterinaria.model;

import java.time.LocalDate;

public class Perro implements Mascota {
    private int id;
    private String nombre;
    private LocalDate fechaNacimiento;
    private double peso;
    private EstadoMascota estado;

    public Perro(String nombre, LocalDate fechaNacimiento, double peso) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    @Override
    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    @Override
    public double getPeso() {
        return peso;
    }

    @Override
    public void setPeso(double peso) {
        this.peso = peso;
    }

    @Override
    public String getTipo() {
        return "Perro";
    }

    @Override
    public void mostrarRecomendaciones() {
        System.out.println("Recomendaciones para perros: paseos diarios, buena alimentación, vacunas al día.");
    }

    @Override
    public boolean quiereJugar() {
        return true;
    }

    @Override
    public void mensajeEstado() {
        System.out.println("El perro está en buen estado.");
    }

    @Override
    public void notificarCambioTemperatura(double nuevaTemp) {
        System.out.println("Temperatura del perro: " + nuevaTemp);
    }

    @Override
    public boolean esCosa() {
        return false;
    }

    @Override
    public boolean esMascota() {
        return true;
    }

    @Override
    public EstadoMascota getEstado() {
        return estado;
    }

    @Override
    public void setEstado(EstadoMascota estado) {
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
} 