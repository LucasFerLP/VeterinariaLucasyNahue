package com.veterinaria.exception;

/** Usuario o contrasenia incorrectos, o datos de registro de empleado invalidos. */
public class AutenticacionException extends Exception {
    public AutenticacionException(String mensaje) {
        super(mensaje);
    }
}
