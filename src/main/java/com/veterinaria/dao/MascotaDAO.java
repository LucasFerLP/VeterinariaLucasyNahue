package com.veterinaria.dao;

import com.veterinaria.dto.MascotaDTO;
import com.veterinaria.exception.DAOException;

import java.util.List;

public interface MascotaDAO extends GenericDAO<MascotaDTO, Integer> {
    List<MascotaDTO> listarDisponibles() throws DAOException;
}
