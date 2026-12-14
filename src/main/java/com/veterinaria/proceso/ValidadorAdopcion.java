package com.veterinaria.proceso;

import com.veterinaria.exception.DatosAdoptanteInvalidosException;
import com.veterinaria.exception.DatosInvalidosException;
import com.veterinaria.exception.MascotaNoDisponibleException;
import com.veterinaria.exception.MascotaNoRegistradaException;
import com.veterinaria.exception.SesionNoIniciadaException;
import com.veterinaria.model.Adoptante;
import com.veterinaria.model.Empleado;
import com.veterinaria.model.Mascota;

import java.time.LocalDate;

/** Reglas de validacion compartidas por el alta y la modificacion de adopciones. */
public final class ValidadorAdopcion {
    private ValidadorAdopcion() {
    }

    public static void validarEmpleado(Empleado empleado) throws SesionNoIniciadaException {
        if (empleado == null || empleado.getId() <= 0) {
            throw new SesionNoIniciadaException();
        }
    }

    public static void validarAdoptante(Adoptante adoptante) throws DatosAdoptanteInvalidosException {
        if (adoptante == null) {
            throw new DatosAdoptanteInvalidosException("Faltan los datos del adoptante");
        }
        if (estaVacio(adoptante.getNombre())) {
            throw new DatosAdoptanteInvalidosException("El nombre del adoptante es obligatorio");
        }
        if (estaVacio(adoptante.getDni())) {
            throw new DatosAdoptanteInvalidosException("El DNI del adoptante es obligatorio");
        }
        if (estaVacio(adoptante.getDireccion())) {
            throw new DatosAdoptanteInvalidosException("La dirección del adoptante es obligatoria");
        }
        if (!adoptante.esMayorDeEdad()) {
            throw new DatosAdoptanteInvalidosException(
                    "El adoptante debe tener al menos " + Adoptante.EDAD_MINIMA + " años");
        }
    }

    public static void validarMascotaRegistrada(Mascota mascota) throws MascotaNoRegistradaException {
        if (mascota == null || mascota.getId() <= 0) {
            throw new MascotaNoRegistradaException("La mascota no está registrada en la veterinaria");
        }
    }

    public static void validarMascotaDisponible(Mascota mascota)
            throws MascotaNoRegistradaException, MascotaNoDisponibleException {
        validarMascotaRegistrada(mascota);
        if (!mascota.isDisponible()) {
            throw new MascotaNoDisponibleException("La mascota " + mascota.getNombre() + " ya fue adoptada");
        }
    }

    public static void validarFecha(LocalDate fecha) throws DatosInvalidosException {
        if (fecha == null) {
            throw new DatosInvalidosException("La fecha de adopción es obligatoria");
        }
        if (fecha.isAfter(LocalDate.now())) {
            throw new DatosInvalidosException("La fecha de adopción no puede ser futura");
        }
    }

    private static boolean estaVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }
}
