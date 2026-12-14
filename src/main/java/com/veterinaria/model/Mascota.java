package com.veterinaria.model;

import java.time.LocalDate;

public interface Mascota extends ElementoContenedor {
    int getId();
    void setId(int id);
    String getNombre();
    void setNombre(String nombre);
    LocalDate getFechaNacimiento();
    void setFechaNacimiento(LocalDate fechaNacimiento);
    double getPeso();
    void setPeso(double peso);
    boolean isDisponible();
    void setDisponible(boolean disponible);

    String getTipo();
    Especie getEspecie();

    /** Recomendaciones de cuidado propias de cada especie (polimorfismo). */
    String getRecomendacionesCuidado();

    // Patron State: el comportamiento depende del estado de salud
    void mostrarRecomendaciones();
    boolean quiereJugar();
    void mensajeEstado();
    void notificarCambioTemperatura(double nuevaTemp);
    EstadoMascota getEstado();
    void setEstado(EstadoMascota estado);
}
