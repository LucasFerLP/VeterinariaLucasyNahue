package com.veterinaria.model;

public class EstadoSaludable implements EstadoMascota {
    @Override
    public void mostrarRecomendaciones() {
        System.out.println("La mascota está saludable. Mantener rutina normal de cuidados.");
    }

    @Override
    public boolean quiereJugar() {
        return true;
    }

    @Override
    public void cambiarEstado(Mascota mascota, EstadoMascota nuevoEstado) {
        mascota.setEstado(nuevoEstado);
    }

    @Override
    public void mensajeEstado() {
        System.out.println("La mascota está en buen estado de salud.");
    }

    @Override
    public void notificarCambioTemperatura(Mascota mascota, double nuevaTemp) {
        if (nuevaTemp > 39.0) {
            System.out.println("¡Alerta! Temperatura elevada detectada.");
            mascota.setEstado(new EstadoRequiereCuidadosEspeciales());
        }
    }

    @Override
    public boolean requiereCuidadosEspeciales() {
        return false;
    }
} 