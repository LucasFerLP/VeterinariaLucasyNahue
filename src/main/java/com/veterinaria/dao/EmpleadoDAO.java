package com.veterinaria.dao;

import com.veterinaria.dto.EmpleadoDTO;
import com.veterinaria.exception.DAOException;

import java.util.Optional;

public interface EmpleadoDAO extends GenericDAO<EmpleadoDTO, Integer> {
    Optional<EmpleadoDTO> buscarPorUsuario(String usuario) throws DAOException;
}
