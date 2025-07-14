package com.veterinaria.model;

import java.time.LocalDate;

public abstract class MascotaBase implements Mascota {
    private String nombre;
    private LocalDate fechaNacimiento;
    private double peso;
    private EstadoMascota estado;

    public MascotaBase(String nombre, LocalDate fechaNacimiento, double peso) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
        this.estado = new EstadoSaludable(); // Estado inicial por defecto
    }

    public EstadoMascota getEstado() {
        return estado;
    }

    public void setEstado(EstadoMascota estado) {
        this.estado = estado;
    }

    public void mostrarRecomendaciones() {
        estado.mostrarRecomendaciones();
    }

    public boolean quiereJugar() {
        return estado.quiereJugar();
    }

    public void mensajeEstado() {
        estado.mensajeEstado();
    }

    public void notificarCambioTemperatura(double nuevaTemp) {
        estado.notificarCambioTemperatura(this, nuevaTemp);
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
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MascotaBase that = (MascotaBase) o;
        return nombre.equals(that.nombre) &&
                fechaNacimiento.equals(that.fechaNacimiento);
    }

    @Override
    public int hashCode() {
        return nombre.hashCode() + fechaNacimiento.hashCode();
    }

    @Override
    public boolean esMascota() {
        return true;
    }

    @Override
    public boolean esCosa() {
        return false;
    }
} 