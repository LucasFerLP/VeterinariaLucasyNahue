package com.veterinaria.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class MascotaTest {
    private LocalDate nacimiento;

    @BeforeEach
    void setUp() {
        nacimiento = LocalDate.of(2021, 3, 15);
    }

    @Test
    @DisplayName("MascotaFactory crea una mascota de la especie pedida")
    void factoryCreaSubclaseCorrecta() {
        // GIVEN / WHEN
        Mascota perro = MascotaFactory.crear(Especie.PERRO, "Toby", nacimiento, 10);
        Mascota gato = MascotaFactory.crear(Especie.GATO, "Michi", nacimiento, 4);
        Mascota conejo = MascotaFactory.crear(Especie.CONEJO, "Bunny", nacimiento, 2);

        // THEN
        assertEquals(Especie.PERRO, perro.getEspecie());
        assertEquals(Especie.GATO, gato.getEspecie());
        assertEquals(Especie.CONEJO, conejo.getEspecie());
        assertEquals("Gato", gato.getTipo());
    }

    @Test
    @DisplayName("Cada especie da sus propias recomendaciones de cuidado (polimorfismo)")
    void recomendacionesPolimorficas() {
        // GIVEN
        Mascota perro = new Perro("Toby", nacimiento, 10);
        Mascota gato = new Gato("Michi", nacimiento, 4);

        // WHEN
        String paraPerro = perro.getRecomendacionesCuidado();
        String paraGato = gato.getRecomendacionesCuidado();

        // THEN
        assertTrue(paraPerro.contains("Paseos"));
        assertTrue(paraGato.contains("Arenero"));
    }

    @Test
    @DisplayName("Especie.desdeTexto reconoce el nombre guardado en la base")
    void especieDesdeTexto() {
        // GIVEN
        String texto = "conejo";

        // WHEN
        Especie especie = Especie.desdeTexto(texto);

        // THEN
        assertEquals(Especie.CONEJO, especie);
        assertThrows(IllegalArgumentException.class, () -> Especie.desdeTexto("Dragon"));
    }

    @Test
    @DisplayName("Una mascota nueva está disponible y saludable")
    void mascotaNuevaDisponibleYSaludable() {
        // GIVEN / WHEN
        Mascota mascota = new Perro("Toby", nacimiento, 10);

        // THEN
        assertTrue(mascota.isDisponible());
        assertFalse(mascota.getEstado().requiereCuidadosEspeciales());
        assertTrue(mascota.quiereJugar());
    }

    @Test
    @DisplayName("Fiebre alta pasa la mascota a 'requiere cuidados especiales' (patron State)")
    void fiebreCambiaEstado() {
        // GIVEN
        Mascota mascota = new Gato("Michi", nacimiento, 4);

        // WHEN
        mascota.notificarCambioTemperatura(39.8);

        // THEN
        assertTrue(mascota.getEstado().requiereCuidadosEspeciales());
        assertFalse(mascota.quiereJugar());
    }

    @Test
    @DisplayName("El Contenedor generico guarda una mascota y la reconoce como tal")
    void contenedorGenerico() {
        // GIVEN
        Contenedor<Mascota> contenedor = new Contenedor<>();
        Mascota mascota = new Perro("Toby", nacimiento, 10);

        // WHEN
        contenedor.agregar(mascota);

        // THEN
        assertFalse(contenedor.esVacio());
        assertTrue(contenedor.esMascota());
        assertFalse(contenedor.esCosa());
        assertSame(mascota, contenedor.obtener());
    }
}
