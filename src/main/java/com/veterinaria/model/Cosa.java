package com.veterinaria.model;

public class Cosa implements ElementoContenedor {
    private String nombre;

    public Cosa(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public boolean esMascota() {
        return false;
    }

    @Override
    public boolean esCosa() {
        return true;
    }

    @Override
    public String toString() {
        return nombre;
    }
} 