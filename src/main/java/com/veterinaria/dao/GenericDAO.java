package com.veterinaria.dao;

import com.veterinaria.exception.DAOException;

import java.util.List;
import java.util.Optional;


public interface GenericDAO<T, K> {
    // Inserta y devuelve la clave generada. //
    K insertar(T dto) throws DAOException;

    Optional<T> buscarPorId(K id) throws DAOException;

    List<T> listarTodos() throws DAOException;

    /** @return true si se actualizo alguna fila. */
    boolean actualizar(T dto) throws DAOException;

    /** @return true si se elimino alguna fila. */
    boolean eliminar(K id) throws DAOException;
}
