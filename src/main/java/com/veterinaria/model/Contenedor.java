package com.veterinaria.model;

public class Contenedor<T extends ElementoContenedor> {
    private T elemento;

    public void agregar(T elemento) {
        this.elemento = elemento;
    }

    public T obtener() {
        return elemento;
    }

    public boolean esVacio() {
        return elemento == null;
    }

    public boolean esMascota() {
        return elemento != null && elemento.esMascota();
    }

    public boolean esCosa() {
        return elemento != null && elemento.esCosa();
    }
} 