package com.veterinaria.exception;

/** La mascota no esta registrada en la veterinaria (no existe en la base). */
public class MascotaNoRegistradaException extends AdopcionException {
    public MascotaNoRegistradaException(String mensaje) {
        super(mensaje);
    }
}
