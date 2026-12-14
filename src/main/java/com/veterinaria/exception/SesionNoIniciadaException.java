package com.veterinaria.exception;

/** Se intento operar sin un empleado logueado. */
public class SesionNoIniciadaException extends AdopcionException {
    public SesionNoIniciadaException() {
        super("Debe iniciar sesión como empleado para realizar esta operación");
    }
}
