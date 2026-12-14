package com.veterinaria.model;

import java.time.LocalDate;
import java.time.Period;

public abstract class MascotaBase implements Mascota {
    private int id;
    private String nombre;
    private LocalDate fechaNacimiento;
    private double peso;
    private boolean disponible;
    private EstadoMascota estado;

    protected MascotaBase(String nombre, LocalDate fechaNacimiento, double peso) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
        this.disponible = true;
        this.estado = new EstadoSaludable(); // Estado inicial por defecto
    }

    @Override
    public String getTipo() {
        return getEspecie().getNombre();
    }

    public int getEdadEnAnios() {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

    @Override
    public EstadoMascota getEstado() {
        return estado;
    }

    @Override
    public void setEstado(EstadoMascota estado) {
        this.estado = estado;
    }

    @Override
    public void mostrarRecomendaciones() {
        estado.mostrarRecomendaciones();
    }

    @Override
    public boolean quiereJugar() {
        return estado.quiereJugar();
    }

    @Override
    public void mensajeEstado() {
        estado.mensajeEstado();
    }

    @Override
    public void notificarCambioTemperatura(double nuevaTemp) {
        estado.notificarCambioTemperatura(this, nuevaTemp);
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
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
    public boolean isDisponible() {
        return disponible;
    }

    @Override
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public boolean esMascota() {
        return true;
    }

    @Override
    public boolean esCosa() {
        return false;
    }

    @Override
    public String toString() {
        return nombre + " (" + getTipo() + ")";
    }
}
