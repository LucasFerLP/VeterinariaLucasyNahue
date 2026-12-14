package com.veterinaria.dao;

import com.veterinaria.dto.AdoptanteDTO;
import com.veterinaria.exception.DAOException;

import java.util.Optional;

public interface AdoptanteDAO extends GenericDAO<AdoptanteDTO, Integer> {
    Optional<AdoptanteDTO> buscarPorDni(String dni) throws DAOException;

    //cantidad de adopciones que referencian a este adoptante. //
    int contarAdopciones(int idAdoptante) throws DAOException;
}
