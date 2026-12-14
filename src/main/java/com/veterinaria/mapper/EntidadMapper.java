package com.veterinaria.mapper;

import com.veterinaria.dto.AdopcionDTO;
import com.veterinaria.dto.AdoptanteDTO;
import com.veterinaria.dto.EmpleadoDTO;
import com.veterinaria.dto.MascotaDTO;
import com.veterinaria.model.Adopcion;
import com.veterinaria.model.Adoptante;
import com.veterinaria.model.Empleado;
import com.veterinaria.model.Especie;
import com.veterinaria.model.Mascota;
import com.veterinaria.model.MascotaFactory;

/** Convierte entidades de dominio en DTO y viceversa (capa de negocio <-> capa DAO). */
public final class EntidadMapper {
    private EntidadMapper() {
    }

    // ---------- Empleado ----------
    public static EmpleadoDTO toDTO(Empleado e) {
        return new EmpleadoDTO(e.getId(), e.getNombre(), e.getUsuario(), e.getPassword());
    }

    public static Empleado toEntidad(EmpleadoDTO dto) {
        Empleado empleado = new Empleado(dto.getNombre(), dto.getUsuario(), dto.getPassword());
        empleado.setId(dto.getId());
        return empleado;
    }

    // ---------- Adoptante ----------
    public static AdoptanteDTO toDTO(Adoptante a) {
        return new AdoptanteDTO(a.getId(), a.getNombre(), a.getDni(), a.getEdad(), a.getDireccion());
    }

    public static Adoptante toEntidad(AdoptanteDTO dto) {
        Adoptante adoptante = new Adoptante(dto.getNombre(), dto.getDni(), dto.getEdad(), dto.getDireccion());
        adoptante.setId(dto.getId());
        return adoptante;
    }

    // ---------- Mascota ----------
    public static MascotaDTO toDTO(Mascota m) {
        return new MascotaDTO(m.getId(), m.getNombre(), m.getTipo(), m.getFechaNacimiento(), m.getPeso(), m.isDisponible());
    }

    public static Mascota toEntidad(MascotaDTO dto) {
        Mascota mascota = MascotaFactory.crear(Especie.desdeTexto(dto.getEspecie()),
                dto.getNombre(), dto.getFechaNacimiento(), dto.getPeso());
        mascota.setId(dto.getId());
        mascota.setDisponible(dto.isDisponible());
        return mascota;
    }

    // ---------- Adopcion ----------
    public static AdopcionDTO toDTO(Adopcion a) {
        return new AdopcionDTO(a.getId(), a.getFecha(),
                toDTO(a.getEmpleado()), toDTO(a.getAdoptante()), toDTO(a.getMascota()));
    }

    public static Adopcion toEntidad(AdopcionDTO dto) {
        Adopcion adopcion = new Adopcion(toEntidad(dto.getEmpleado()), toEntidad(dto.getAdoptante()),
                toEntidad(dto.getMascota()), dto.getFecha());
        adopcion.setId(dto.getId());
        return adopcion;
    }
}
