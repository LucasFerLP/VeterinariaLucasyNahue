package com.veterinaria.model;

public interface EstadoMascota {
    void mostrarRecomendaciones();
    boolean quiereJugar();
    void cambiarEstado(Mascota mascota, EstadoMascota nuevoEstado);
    void mensajeEstado();
    void notificarCambioTemperatura(Mascota mascota, double nuevaTemp);
    boolean requiereCuidadosEspeciales();
} 