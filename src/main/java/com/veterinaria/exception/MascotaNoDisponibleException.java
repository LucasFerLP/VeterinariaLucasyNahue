package com.veterinaria.exception;

/** La mascota ya fue adoptada y no puede asignarse a otra adopcion. */
public class MascotaNoDisponibleException extends AdopcionException {
    public MascotaNoDisponibleException(String mensaje) {
        super(mensaje);
    }
}
