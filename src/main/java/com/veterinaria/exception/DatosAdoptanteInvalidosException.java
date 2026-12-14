package com.veterinaria.exception;

/** Los datos obligatorios del adoptante faltan o son incorrectos. */
public class DatosAdoptanteInvalidosException extends AdopcionException {
    public DatosAdoptanteInvalidosException(String mensaje) {
        super(mensaje);
    }
}
