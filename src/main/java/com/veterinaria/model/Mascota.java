package com.veterinaria.model;

import java.time.LocalDate;

public interface Mascota extends ElementoContenedor {
    String getNombre();
    void setNombre(String nombre);
    LocalDate getFechaNacimiento();
    void setFechaNacimiento(LocalDate fechaNacimiento);
    double getPeso();
    void setPeso(double peso);
    String getTipo();
    void mostrarRecomendaciones();
    boolean quiereJugar();
    void mensajeEstado();
    void notificarCambioTemperatura(double nuevaTemp);
    EstadoMascota getEstado();
    void setEstado(EstadoMascota estado);
} 