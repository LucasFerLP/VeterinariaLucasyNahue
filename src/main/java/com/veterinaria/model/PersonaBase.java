package com.veterinaria.model;

/** Atributos comunes a toda persona. No tiene sentido instanciarla directamente. */
public abstract class PersonaBase implements Persona {
    private int id;
    private String nombre;

    protected PersonaBase(String nombre) {
        this.nombre = nombre;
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
    public String toString() {
        return nombre;
    }
}
