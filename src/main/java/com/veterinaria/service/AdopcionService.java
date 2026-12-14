package com.veterinaria.service;

import com.veterinaria.dao.AdopcionDAO;
import com.veterinaria.dao.MascotaDAO;
import com.veterinaria.dao.impl.AdopcionDAOImpl;
import com.veterinaria.dao.impl.MascotaDAOImpl;
import com.veterinaria.dto.AdopcionDTO;
import com.veterinaria.exception.AdopcionException;
import com.veterinaria.exception.AdopcionNoEncontradaException;
import com.veterinaria.exception.DAOException;
import com.veterinaria.exception.MascotaNoRegistradaException;
import com.veterinaria.mapper.EntidadMapper;
import com.veterinaria.model.Adopcion;
import com.veterinaria.model.Adoptante;
import com.veterinaria.model.Empleado;
import com.veterinaria.model.Mascota;
import com.veterinaria.model.Ticket;
import com.veterinaria.model.VeterinariaUtils;
import com.veterinaria.proceso.ProcesoAdopcion;
import com.veterinaria.proceso.ValidadorAdopcion;
import com.veterinaria.session.SesionEmpleado;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Casos de uso de adopciones: alta, historial, modificacion y baja.
 * Todas las operaciones requieren un empleado logueado (SesionEmpleado) singleton.
 */
public class AdopcionService {
    private final AdopcionDAO adopcionDAO;
    private final MascotaDAO mascotaDAO;

    public AdopcionService() {
        this(new AdopcionDAOImpl(), new MascotaDAOImpl());
    }

    public AdopcionService(AdopcionDAO adopcionDAO, MascotaDAO mascotaDAO) {
        this.adopcionDAO = adopcionDAO;
        this.mascotaDAO = mascotaDAO;
    }

    /** Registra una adopcion nueva y devuelve el ticket con los datos persistidos. */
    public Ticket registrar(Adoptante adoptante, Mascota mascotaElegida) throws AdopcionException, DAOException {
        Empleado empleado = SesionEmpleado.getInstance().getEmpleadoActual();
        Mascota mascota = recargarMascota(mascotaElegida);

        Adopcion adopcion = new Adopcion(empleado, adoptante, mascota, LocalDate.now());
        List<String> pasos = ProcesoAdopcion.para(adopcion).procesar();

        int id = adopcionDAO.insertar(EntidadMapper.toDTO(adopcion));
        return new Ticket(buscar(id), pasos);
    }

    public List<Adopcion> listarHistorial() throws DAOException {
        List<Adopcion> historial = new ArrayList<>();
        for (AdopcionDTO dto : adopcionDAO.listarTodos()) {
            historial.add(EntidadMapper.toEntidad(dto));
        }
        return historial;
    }

    public Adopcion buscar(int idAdopcion) throws AdopcionNoEncontradaException, DAOException {
        return adopcionDAO.buscarPorId(idAdopcion)
                .map(EntidadMapper::toEntidad)
                .orElseThrow(() -> new AdopcionNoEncontradaException(idAdopcion));
    }

    /**
     * Guarda los cambios de una adopcion existente: datos del adoptante, mascota asociada y fecha.
     * El DNI del adoptante no se modifica porque lo identifica.
     */
    public Adopcion modificar(Adopcion modificada) throws AdopcionException, DAOException {
        SesionEmpleado.getInstance().getEmpleadoActual();
        Adopcion original = buscar(modificada.getId());

        Adoptante adoptante = modificada.getAdoptante();
        if (!original.getAdoptante().getDni().equals(adoptante.getDni())) {
            throw new AdopcionException("El DNI del adoptante no se puede modificar");
        }
        ValidadorAdopcion.validarAdoptante(adoptante);
        ValidadorAdopcion.validarFecha(modificada.getFecha());

        Mascota nueva = recargarMascota(modificada.getMascota());
        boolean cambiaMascota = nueva.getId() != original.getMascota().getId();
        if (cambiaMascota) {
            ValidadorAdopcion.validarMascotaDisponible(nueva);
        }
        modificada.setMascota(nueva);
        modificada.setEmpleado(original.getEmpleado());

        if (!adopcionDAO.actualizar(EntidadMapper.toDTO(modificada))) {
            throw new AdopcionNoEncontradaException(modificada.getId());
        }
        return buscar(modificada.getId());
    }

    /** Elimina la adopcion; la mascota vuelve a estar disponible. */
    public void eliminar(int idAdopcion) throws AdopcionException, DAOException {
        SesionEmpleado.getInstance().getEmpleadoActual();
        if (!adopcionDAO.eliminar(idAdopcion)) {
            throw new AdopcionNoEncontradaException(idAdopcion);
        }
    }

    public Map<String, Long> resumenPorEspecie(List<Adopcion> adopciones) {
        return VeterinariaUtils.contarMascotasPorEspecie(adopciones);
    }

    //Lee la mascota desde la base para trabajar con su disponibilidad real. //
    private Mascota recargarMascota(Mascota mascota) throws MascotaNoRegistradaException, DAOException {
        ValidadorAdopcion.validarMascotaRegistrada(mascota);
        return mascotaDAO.buscarPorId(mascota.getId())
                .map(EntidadMapper::toEntidad)
                .orElseThrow(() -> new MascotaNoRegistradaException("La mascota no está registrada en la veterinaria"));
    }
}
