package com.veterinaria.session;

import com.veterinaria.exception.SesionNoIniciadaException;
import com.veterinaria.model.Empleado;

import java.time.LocalDateTime;

/**
 * Singleton que mantiene la sesion del empleado logueado.
 * Hay una unica sesion en toda la aplicacion y se accede a ella desde cualquier capa.
 */
public final class SesionEmpleado {
    private static SesionEmpleado instance;

    private Empleado empleado;
    private LocalDateTime inicio;

    private SesionEmpleado() {
    }

    public static synchronized SesionEmpleado getInstance() {
        if (instance == null) {
            instance = new SesionEmpleado();
        }
        return instance;
    }

    public void iniciar(Empleado empleado) {
        if (empleado == null) {
            throw new IllegalArgumentException("El empleado no puede ser null");
        }
        this.empleado = empleado;
        this.inicio = LocalDateTime.now();
    }

    public void cerrar() {
        this.empleado = null;
        this.inicio = null;
    }

    public boolean estaActiva() {
        return empleado != null;
    }

    /** Devuelve el empleado logueado o lanza una excepcion si no hay sesion. */
    public Empleado getEmpleadoActual() throws SesionNoIniciadaException {
        if (!estaActiva()) {
            throw new SesionNoIniciadaException();
        }
        return empleado;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }
}
