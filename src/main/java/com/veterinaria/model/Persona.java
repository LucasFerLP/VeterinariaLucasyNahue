package com.veterinaria.model;

/** Contrato comun para las personas del sistema (empleados y adoptantes). */
public interface Persona {
    int getId();
    void setId(int id);
    String getNombre();
    void setNombre(String nombre);

    /** Identificador de negocio: DNI para el adoptante, usuario para el empleado. */
    String getIdentificacion();

    /** Rol de la persona dentro de la veterinaria. */
    String getRol();

    default String getDescripcion() {
        return getRol() + ": " + getNombre() + " (" + getIdentificacion() + ")";
    }
}
