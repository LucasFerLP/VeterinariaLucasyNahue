package com.veterinaria.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonaTest {

    @Test
    @DisplayName("La identificacion depende del tipo de persona (polimorfismo)")
    void identificacionPolimorfica() {
        // GIVEN
        Persona adoptante = new Adoptante("Juan Perez", "30111222", 30, "Calle Falsa 123");
        Persona empleado = new Empleado("Ana Lopez", "ana", "1234");

        // WHEN / THEN
        assertEquals("30111222", adoptante.getIdentificacion());
        assertEquals("ana", empleado.getIdentificacion());
        assertEquals("Adoptante: Juan Perez (30111222)", adoptante.getDescripcion());
    }

    @Test
    @DisplayName("Un adoptante de 17 años no es mayor de edad")
    void adoptanteMenorDeEdad() {
        // GIVEN
        Adoptante adoptante = new Adoptante("Lucia", "40111222", 17, "Av. Siempreviva 742");

        // WHEN
        boolean mayor = adoptante.esMayorDeEdad();

        // THEN
        assertFalse(mayor);
    }

    @Test
    @DisplayName("El empleado verifica su contraseña")
    void empleadoVerificaPassword() {
        // GIVEN
        Empleado empleado = new Empleado("Ana Lopez", "ana", "1234");

        // WHEN / THEN
        assertTrue(empleado.verificarPassword("1234"));
        assertFalse(empleado.verificarPassword("otra"));
    }
}
