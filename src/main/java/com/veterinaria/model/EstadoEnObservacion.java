package com.veterinaria.model;

public class EstadoEnObservacion implements EstadoMascota {
    private final EmailSenderI emailSender;

    public EstadoEnObservacion(EmailSenderI emailSender) {
        this.emailSender = emailSender;
    }

    @Override
    public void mostrarRecomendaciones() {
        System.out.println("La mascota está en observación:");
        System.out.println("- Mantener en aislamiento");
        System.out.println("- Control médico constante");
        System.out.println("- No permitir contacto con otras mascotas");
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
        System.out.println(" La mascota está en observación y requiere reposo absoluto.");
    }

    @Override
    public void notificarCambioTemperatura(Mascota mascota, double nuevaTemp) {
        if (nuevaTemp < 37.0) {
            System.out.println("¡Alerta! Temperatura muy baja detectada.");
            emailSender.enviar(
                "veterinaria@veterinaria.com",
                "veterinario@veterinaria.com",
                "Alerta: Temperatura baja",
                "La mascota " + mascota.getNombre() + " tiene temperatura baja: " + nuevaTemp
            );
        } else if (nuevaTemp > 41.0) {
            System.out.println("¡EMERGENCIA! Temperatura extremadamente alta.");
            emailSender.enviar(
                "veterinaria@veterinaria.com",
                "veterinario@veterinaria.com",
                "Alerta: Temperatura alta",
                "La mascota " + mascota.getNombre() + " tiene temperatura alta: " + nuevaTemp
            );
        }
    }

    @Override
    public boolean requiereCuidadosEspeciales() {
        return true;
    }
} 