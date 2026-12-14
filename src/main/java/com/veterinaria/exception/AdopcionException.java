package com.veterinaria.exception;

/**
 * Excepcion base (checked) para las reglas de negocio del proceso de adopcion.
 * Las subclases expresan cada error concreto del dominio.
 */
public class AdopcionException extends Exception {
    public AdopcionException(String mensaje) {
        super(mensaje);
    }

    public AdopcionException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
