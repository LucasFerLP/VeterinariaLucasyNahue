package com.veterinaria.service;

import com.veterinaria.BaseDatosDePrueba;
import com.veterinaria.exception.AutenticacionException;
import com.veterinaria.model.Empleado;
import com.veterinaria.session.SesionEmpleado;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmpleadoServiceTest {
    private EmpleadoService empleadoService;

    @BeforeAll
    static void configurarBase() {
        BaseDatosDePrueba.configurar();
    }

    @BeforeEach
    void setUp() {
        empleadoService = new EmpleadoService();
    }

    @AfterEach
    void tearDown() {
        SesionEmpleado.getInstance().cerrar();
    }

    @Test
    @DisplayName("Login correcto inicia la sesión del empleado")
    void loginCorrecto() throws Exception {
        // GIVEN
        String usuario = "admin";
        String password = "admin";

        // WHEN
        Empleado empleado = empleadoService.iniciarSesion(usuario, password);

        // THEN
        assertTrue(SesionEmpleado.getInstance().estaActiva());
        assertEquals(empleado.getId(), SesionEmpleado.getInstance().getEmpleadoActual().getId());
    }

    @Test
    @DisplayName("Contraseña incorrecta no inicia sesión")
    void loginIncorrecto() {
        // GIVEN
        String password = "incorrecta";

        // WHEN / THEN
        assertThrows(AutenticacionException.class, () -> empleadoService.iniciarSesion("admin", password));
        assertFalse(SesionEmpleado.getInstance().estaActiva());
    }

    @Test
    @DisplayName("No se puede registrar dos veces el mismo usuario")
    void usuarioDuplicado() throws Exception {
        // GIVEN
        String usuario = "u" + BaseDatosDePrueba.dniUnico();
        empleadoService.registrar("Carla Diaz", usuario, "clave");

        // WHEN / THEN
        assertThrows(AutenticacionException.class, () -> empleadoService.registrar("Otra", usuario, "clave"));
    }

    @Test
    @DisplayName("Cerrar sesión deja la sesión inactiva")
    void cerrarSesion() throws Exception {
        // GIVEN
        empleadoService.iniciarSesion("admin", "admin");

        // WHEN
        empleadoService.cerrarSesion();

        // THEN
        assertFalse(SesionEmpleado.getInstance().estaActiva());
    }
}
