package com.veterinaria.model;

import java.util.Random;

public class EstadoRequiereCuidadosEspeciales implements EstadoMascota {
    @Override
    public void mostrarRecomendaciones() {
        System.out.println("La mascota requiere cuidados especiales:");
        System.out.println("- Mantener en ambiente tranquilo");
        System.out.println("- Administrar medicamentos según prescripción");
        System.out.println("- Monitorear temperatura regularmente");
    }

    @Override
    public boolean quiereJugar() {
        return false;
    }

    @Override
    public void cambiarEstado(Mascota mascota, EstadoMascota nuevoEstado) {
        mascota.setEstado(nuevoEstado);
    }

    @Override
    public void mensajeEstado() {
        System.out.println(" La mascota requiere cuidados especiales y no debe realizar actividad física.");
    }

    @Override
    public void notificarCambioTemperatura(Mascota mascota, double nuevaTemp) {
        if (nuevaTemp > 40.0) {
            System.out.println("¡URGENTE! Temperatura crítica detectada.");
            mascota.setEstado(new EstadoEnObservacion(new EmailSender()));
        }
    }

    @Override
    public boolean requiereCuidadosEspeciales() {
        return true;
    }
} 