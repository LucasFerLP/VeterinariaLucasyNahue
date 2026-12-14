package com.veterinaria.proceso;

import com.veterinaria.exception.AdopcionException;
import com.veterinaria.exception.DatosAdoptanteInvalidosException;
import com.veterinaria.exception.DatosInvalidosException;
import com.veterinaria.exception.MascotaNoDisponibleException;
import com.veterinaria.exception.MascotaNoRegistradaException;
import com.veterinaria.exception.SesionNoIniciadaException;
import com.veterinaria.model.Adopcion;
import com.veterinaria.model.Adoptante;
import com.veterinaria.model.Empleado;
import com.veterinaria.model.Gato;
import com.veterinaria.model.Mascota;
import com.veterinaria.model.Perro;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProcesoAdopcionTest {
    private Empleado empleado;
    private Adoptante adoptante;
    private Mascota gato;

    @BeforeEach
    void setUp() {
        empleado = new Empleado("Ana Lopez", "ana", "1234");
        empleado.setId(1);
        adoptante = new Adoptante("Juan Perez", "30111222", 30, "Calle Falsa 123");
        gato = new Gato("Michi", LocalDate.of(2021, 3, 15), 4.2);
        gato.setId(10);
    }

    @Test
    @DisplayName("Proceso valido de un gato incluye los pasos especificos de la especie")
    void procesoGatoValido() throws AdopcionException {
        // GIVEN
        Adopcion adopcion = new Adopcion(empleado, adoptante, gato, LocalDate.now());

        // WHEN
        ProcesoAdopcion proceso = ProcesoAdopcion.para(adopcion);
        List<String> pasos = proceso.procesar();

        // THEN
        assertTrue(pasos.contains("Comprobar si es necesario entregar arenero"));
        assertFalse(pasos.contains("Entregar correa y chapita identificatoria"));
        assertEquals("Ticket de adopción generado", pasos.get(pasos.size() - 1));
    }

    @Test
    @DisplayName("Un adoptante menor de edad no puede adoptar")
    void adoptanteMenorDeEdad() {
        // GIVEN
        Adoptante menor = new Adoptante("Lucia", "40111222", 16, "Av. Siempreviva 742");
        Adopcion adopcion = new Adopcion(empleado, menor, gato, LocalDate.now());

        // WHEN / THEN
        assertThrows(DatosAdoptanteInvalidosException.class, () -> ProcesoAdopcion.para(adopcion).procesar());
    }

    @Test
    @DisplayName("Un adoptante sin dirección es rechazado")
    void adoptanteSinDireccion() {
        // GIVEN
        Adoptante sinDireccion = new Adoptante("Juan Perez", "30111222", 30, "  ");
        Adopcion adopcion = new Adopcion(empleado, sinDireccion, gato, LocalDate.now());

        // WHEN
        DatosAdoptanteInvalidosException ex = assertThrows(DatosAdoptanteInvalidosException.class,
                () -> ProcesoAdopcion.para(adopcion).procesar());

        // THEN
        assertTrue(ex.getMessage().contains("dirección"));
    }

    @Test
    @DisplayName("Una mascota sin id (no registrada) no se puede adoptar")
    void mascotaNoRegistrada() {
        // GIVEN
        Mascota noRegistrada = new Perro("Rocky", LocalDate.of(2019, 8, 20), 15);
        Adopcion adopcion = new Adopcion(empleado, adoptante, noRegistrada, LocalDate.now());

        // WHEN / THEN
        assertThrows(MascotaNoRegistradaException.class, () -> ProcesoAdopcion.para(adopcion).procesar());
    }

    @Test
    @DisplayName("Una mascota ya adoptada no se puede volver a adoptar")
    void mascotaYaAdoptada() {
        // GIVEN
        gato.setDisponible(false);
        Adopcion adopcion = new Adopcion(empleado, adoptante, gato, LocalDate.now());

        // WHEN / THEN
        assertThrows(MascotaNoDisponibleException.class, () -> ProcesoAdopcion.para(adopcion).procesar());
    }

    @Test
    @DisplayName("Sin empleado logueado el proceso se rechaza")
    void sinEmpleado() {
        // GIVEN
        Adopcion adopcion = new Adopcion(null, adoptante, gato, LocalDate.now());

        // WHEN / THEN
        assertThrows(SesionNoIniciadaException.class, () -> ProcesoAdopcion.para(adopcion).procesar());
    }

    @Test
    @DisplayName("La fecha de adopción no puede ser futura")
    void fechaFutura() {
        // GIVEN
        LocalDate maniana = LocalDate.now().plusDays(1);

        // WHEN / THEN
        assertThrows(DatosInvalidosException.class, () -> ValidadorAdopcion.validarFecha(maniana));
    }
}
