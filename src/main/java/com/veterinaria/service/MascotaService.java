package com.veterinaria.service;

import com.veterinaria.dao.MascotaDAO;
import com.veterinaria.dao.impl.MascotaDAOImpl;
import com.veterinaria.dto.MascotaDTO;
import com.veterinaria.exception.DAOException;
import com.veterinaria.exception.DatosInvalidosException;
import com.veterinaria.exception.MascotaNoDisponibleException;
import com.veterinaria.exception.MascotaNoRegistradaException;
import com.veterinaria.mapper.EntidadMapper;
import com.veterinaria.model.Especie;
import com.veterinaria.model.Mascota;
import com.veterinaria.model.MascotaFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Alta, consulta y baja de las mascotas de la veterinaria. */
public class MascotaService {
    private final MascotaDAO mascotaDAO;

    public MascotaService() {
        this(new MascotaDAOImpl());
    }

    public MascotaService(MascotaDAO mascotaDAO) {
        this.mascotaDAO = mascotaDAO;
    }

    public Mascota registrar(Especie especie, String nombre, LocalDate fechaNacimiento, double peso)
            throws DatosInvalidosException, DAOException {
        if (especie == null) {
            throw new DatosInvalidosException("Debe elegir la especie");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatosInvalidosException("El nombre de la mascota es obligatorio");
        }
        if (fechaNacimiento == null || fechaNacimiento.isAfter(LocalDate.now())) {
            throw new DatosInvalidosException("La fecha de nacimiento no puede ser futura");
        }
        if (peso <= 0) {
            throw new DatosInvalidosException("El peso debe ser mayor a 0");
        }
        Mascota mascota = MascotaFactory.crear(especie, nombre.trim(), fechaNacimiento, peso);
        mascota.setId(mascotaDAO.insertar(EntidadMapper.toDTO(mascota)));
        return mascota;
    }

    public List<Mascota> listarTodas() throws DAOException {
        return aEntidades(mascotaDAO.listarTodos());
    }

    public List<Mascota> listarDisponibles() throws DAOException {
        return aEntidades(mascotaDAO.listarDisponibles());
    }

    public Mascota buscar(int id) throws MascotaNoRegistradaException, DAOException {
        return mascotaDAO.buscarPorId(id)
                .map(EntidadMapper::toEntidad)
                .orElseThrow(() -> new MascotaNoRegistradaException("No existe la mascota con id " + id));
    }

    /** Una mascota adoptada no se puede borrar: primero hay que eliminar su adopcion. */
    public void eliminar(int idMascota) throws MascotaNoRegistradaException, MascotaNoDisponibleException, DAOException {
        Mascota mascota = buscar(idMascota);
        if (!mascota.isDisponible()) {
            throw new MascotaNoDisponibleException(
                    mascota.getNombre() + " está adoptada. Elimine primero la adopción asociada.");
        }
        mascotaDAO.eliminar(idMascota);
    }

    private List<Mascota> aEntidades(List<MascotaDTO> dtos) {
        List<Mascota> mascotas = new ArrayList<>();
        for (MascotaDTO dto : dtos) {
            mascotas.add(EntidadMapper.toEntidad(dto));
        }
        return mascotas;
    }
}
