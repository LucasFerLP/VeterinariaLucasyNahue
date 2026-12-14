package com.veterinaria.exception;

/** Datos de entrada invalidos (mascota, empleado, fechas, etc.). */
public class DatosInvalidosException extends AdopcionException {
    public DatosInvalidosException(String mensaje) {
        super(mensaje);
    }
}
