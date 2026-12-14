package com.veterinaria.model;

/** Especies que maneja la veterinaria. El nombre visible es el que se guarda en la base. */
public enum Especie {
    PERRO("Perro"),
    GATO("Gato"),
    CONEJO("Conejo");

    private final String nombre;

    Especie(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public static Especie desdeTexto(String texto) {
        for (Especie especie : values()) {
            if (especie.nombre.equalsIgnoreCase(texto) || especie.name().equalsIgnoreCase(texto)) {
                return especie;
            }
        }
        throw new IllegalArgumentException("Especie desconocida: " + texto);
    }

    @Override
    public String toString() {
        return nombre;
    }
}
