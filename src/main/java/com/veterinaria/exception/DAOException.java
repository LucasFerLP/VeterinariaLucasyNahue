package com.veterinaria.exception;

/**
 * Envuelve las SQLException dentro de la capa DAO para que las capas superiores
 * no dependan de java.sql. Es checked: obliga a quien la usa a manejarla.
 */
public class DAOException extends Exception {
    public DAOException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }

    public DAOException(String mensaje) {
        super(mensaje);
    }
}
