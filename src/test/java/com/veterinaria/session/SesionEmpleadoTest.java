package com.veterinaria.session;

import com.veterinaria.exception.SesionNoIniciadaException;
import com.veterinaria.model.Empleado;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SesionEmpleadoTest {

    @AfterEach
    void cerrarSesion() {
        SesionEmpleado.getInstance().cerrar();
    }

    @Test
    @DisplayName("getInstance siempre devuelve la misma sesión (Singleton)")
    void singletonDevuelveMismaInstancia() {
        // GIVEN / WHEN
        SesionEmpleado primera = SesionEmpleado.getInstance();
        SesionEmpleado segunda = SesionEmpleado.getInstance();

        // THEN
        assertSame(primera, segunda);
    }

    @Test
    @DisplayName("Al iniciar sesión el empleado queda disponible para toda la aplicacion")
    void iniciarSesionGuardaEmpleado() throws SesionNoIniciadaException {
        // GIVEN
        Empleado empleado = new Empleado("Ana Lopez", "ana", "1234");

        // WHEN
        SesionEmpleado.getInstance().iniciar(empleado);

        // THEN
        assertTrue(SesionEmpleado.getInstance().estaActiva());
        assertSame(empleado, SesionEmpleado.getInstance().getEmpleadoActual());
        assertNotNull(SesionEmpleado.getInstance().getInicio());
    }

    @Test
    @DisplayName("Sin sesión iniciada, pedir el empleado lanza SesionNoIniciadaException")
    void sinSesionLanzaExcepcion() {
        // GIVEN
        SesionEmpleado.getInstance().cerrar();

        // WHEN / THEN
        assertFalse(SesionEmpleado.getInstance().estaActiva());
        assertThrows(SesionNoIniciadaException.class, () -> SesionEmpleado.getInstance().getEmpleadoActual());
    }
}
