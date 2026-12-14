package com.veterinaria.exception;

/** Se intento modificar o eliminar una adopcion que no existe. */
public class AdopcionNoEncontradaException extends AdopcionException {
    public AdopcionNoEncontradaException(int idAdopcion) {
        super("No existe la adopción con id " + idAdopcion);
    }
}
