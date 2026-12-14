package com.veterinaria.service;

import com.veterinaria.BaseDatosDePrueba;
import com.veterinaria.exception.DatosInvalidosException;
import com.veterinaria.exception.MascotaNoDisponibleException;
import com.veterinaria.exception.MascotaNoRegistradaException;
import com.veterinaria.model.Adoptante;
import com.veterinaria.model.Especie;
import com.veterinaria.model.Mascota;
import com.veterinaria.session.SesionEmpleado;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class MascotaServiceTest {
    private MascotaService mascotaService;

    @BeforeAll
    static void configurarBase() {
        BaseDatosDePrueba.configurar();
    }

    @BeforeEach
    void setUp() {
        mascotaService = new MascotaService();
    }

    @AfterEach
    void tearDown() {
        SesionEmpleado.getInstance().cerrar();
    }

    @Test
    @DisplayName("Registrar una mascota la deja disponible para adoptar")
    void registrarMascota() throws Exception {
        // GIVEN
        LocalDate nacimiento = LocalDate.of(2022, 5, 1);

        // WHEN
        Mascota mascota = mascotaService.registrar(Especie.CONEJO, "Tambor", nacimiento, 1.8);

        // THEN
        assertTrue(mascota.getId() > 0);
        assertTrue(mascotaService.listarDisponibles().stream().anyMatch(m -> m.getId() == mascota.getId()));
    }

    @Test
    @DisplayName("Un peso negativo es rechazado")
    void pesoInvalido() {
        // GIVEN
        double peso = -3;

        // WHEN / THEN
        assertThrows(DatosInvalidosException.class,
                () -> mascotaService.registrar(Especie.GATO, "Garfield", LocalDate.of(2020, 1, 1), peso));
    }

    @Test
    @DisplayName("No se puede eliminar una mascota adoptada")
    void noEliminaMascotaAdoptada() throws Exception {
        // GIVEN
        new EmpleadoService().iniciarSesion("admin", "admin");
        Mascota mascota = mascotaService.registrar(Especie.PERRO, "Pancho", LocalDate.of(2020, 1, 1), 9);
        new AdopcionService().registrar(
                new Adoptante("Pedro", BaseDatosDePrueba.dniUnico(), 35, "Calle 2"), mascota);

        // WHEN / THEN
        assertThrows(MascotaNoDisponibleException.class, () -> mascotaService.eliminar(mascota.getId()));
    }

    @Test
    @DisplayName("Eliminar una mascota disponible la borra de la base")
    void eliminarMascotaDisponible() throws Exception {
        // GIVEN
        Mascota mascota = mascotaService.registrar(Especie.GATO, "Tom", LocalDate.of(2020, 1, 1), 5);

        // WHEN
        mascotaService.eliminar(mascota.getId());

        // THEN
        assertThrows(MascotaNoRegistradaException.class, () -> mascotaService.buscar(mascota.getId()));
    }
}
