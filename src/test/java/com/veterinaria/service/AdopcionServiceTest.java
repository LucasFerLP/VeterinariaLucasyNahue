package com.veterinaria.service;

import com.veterinaria.BaseDatosDePrueba;
import com.veterinaria.dao.impl.AdoptanteDAOImpl;
import com.veterinaria.exception.AdopcionException;
import com.veterinaria.exception.AdopcionNoEncontradaException;
import com.veterinaria.exception.DAOException;
import com.veterinaria.exception.MascotaNoDisponibleException;
import com.veterinaria.exception.SesionNoIniciadaException;
import com.veterinaria.model.Adopcion;
import com.veterinaria.model.Adoptante;
import com.veterinaria.model.Especie;
import com.veterinaria.model.Mascota;
import com.veterinaria.model.Ticket;
import com.veterinaria.session.SesionEmpleado;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/** Pruebas de integracion de los casos de uso de adopcion contra H2 en memoria. */
class AdopcionServiceTest {
    private AdopcionService adopcionService;
    private MascotaService mascotaService;
    private AdoptanteDAOImpl adoptanteDAO;

    @BeforeAll
    static void configurarBase() {
        BaseDatosDePrueba.configurar();
    }

    @BeforeEach
    void setUp() throws Exception {
        adopcionService = new AdopcionService();
        mascotaService = new MascotaService();
        adoptanteDAO = new AdoptanteDAOImpl();
        new EmpleadoService().iniciarSesion("admin", "admin"); // empleado sembrado por DatabaseManager
    }

    @AfterEach
    void tearDown() {
        SesionEmpleado.getInstance().cerrar();
    }

    private Mascota nuevaMascota(String nombre) throws Exception {
        return mascotaService.registrar(Especie.PERRO, nombre, LocalDate.of(2020, 1, 1), 10);
    }

    private Adoptante nuevoAdoptante() {
        return new Adoptante("Juan Perez", BaseDatosDePrueba.dniUnico(), 30, "Calle Falsa 123");
    }

    @Test
    @DisplayName("Registrar una adopción la persiste y marca la mascota como adoptada")
    void registrarAdopcion() throws Exception {
        // GIVEN
        Mascota mascota = nuevaMascota("Toby");
        Adoptante adoptante = nuevoAdoptante();

        // WHEN
        Ticket ticket = adopcionService.registrar(adoptante, mascota);

        // THEN
        Adopcion guardada = adopcionService.buscar(ticket.getAdopcion().getId());
        assertEquals(adoptante.getDni(), guardada.getAdoptante().getDni());
        assertEquals("admin", guardada.getEmpleado().getUsuario());
        assertFalse(mascotaService.buscar(mascota.getId()).isDisponible());
        assertTrue(ticket.toString().contains("Toby"));
    }

    @Test
    @DisplayName("No se puede adoptar dos veces la misma mascota")
    void mascotaYaAdoptadaNoSeRepite() throws Exception {
        // GIVEN
        Mascota mascota = nuevaMascota("Rex");
        adopcionService.registrar(nuevoAdoptante(), mascota);

        // WHEN / THEN
        assertThrows(MascotaNoDisponibleException.class,
                () -> adopcionService.registrar(nuevoAdoptante(), mascota));
    }

    @Test
    @DisplayName("Modificar la dirección actualiza al adoptante en la base")
    void modificarDireccion() throws Exception {
        // GIVEN
        Ticket ticket = adopcionService.registrar(nuevoAdoptante(), nuevaMascota("Coco"));
        Adopcion adopcion = adopcionService.buscar(ticket.getAdopcion().getId());

        // WHEN
        adopcion.getAdoptante().setDireccion("Av. Nueva 456");
        adopcionService.modificar(adopcion);

        // THEN
        Adopcion actualizada = adopcionService.buscar(adopcion.getId());
        assertEquals("Av. Nueva 456", actualizada.getAdoptante().getDireccion());
        assertEquals("Av. Nueva 456",
                adoptanteDAO.buscarPorDni(adopcion.getAdoptante().getDni()).orElseThrow().getDireccion());
    }

    @Test
    @DisplayName("Cambiar la mascota libera la anterior y reserva la nueva")
    void cambiarMascota() throws Exception {
        // GIVEN
        Mascota anterior = nuevaMascota("Max");
        Mascota nueva = nuevaMascota("Bobby");
        Ticket ticket = adopcionService.registrar(nuevoAdoptante(), anterior);
        Adopcion adopcion = adopcionService.buscar(ticket.getAdopcion().getId());

        // WHEN
        adopcion.setMascota(nueva);
        adopcionService.modificar(adopcion);

        // THEN
        assertEquals(nueva.getId(), adopcionService.buscar(adopcion.getId()).getMascota().getId());
        assertTrue(mascotaService.buscar(anterior.getId()).isDisponible());
        assertFalse(mascotaService.buscar(nueva.getId()).isDisponible());
    }

    @Test
    @DisplayName("No se puede cambiar a una mascota que ya pertenece a otra adopción")
    void cambiarAMascotaAdoptadaFalla() throws Exception {
        // GIVEN
        Mascota mascotaA = nuevaMascota("Uno");
        Mascota mascotaB = nuevaMascota("Dos");
        Ticket ticketA = adopcionService.registrar(nuevoAdoptante(), mascotaA);
        adopcionService.registrar(nuevoAdoptante(), mascotaB);
        Adopcion adopcionA = adopcionService.buscar(ticketA.getAdopcion().getId());

        // WHEN
        adopcionA.setMascota(mascotaB);

        // THEN
        assertThrows(MascotaNoDisponibleException.class, () -> adopcionService.modificar(adopcionA));
        assertEquals(mascotaA.getId(), adopcionService.buscar(adopcionA.getId()).getMascota().getId());
    }

    @Test
    @DisplayName("El DNI del adoptante no se puede modificar")
    void dniNoModificable() throws Exception {
        // GIVEN
        Ticket ticket = adopcionService.registrar(nuevoAdoptante(), nuevaMascota("Lola"));
        Adopcion original = adopcionService.buscar(ticket.getAdopcion().getId());
        Adopcion modificada = new Adopcion(original.getEmpleado(),
                new Adoptante("Juan Perez", "OTRO-DNI", 30, "Calle Falsa 123"), original.getMascota(), original.getFecha());
        modificada.setId(original.getId());

        // WHEN / THEN
        assertThrows(AdopcionException.class, () -> adopcionService.modificar(modificada));
    }

    @Test
    @DisplayName("Eliminar una adopción libera la mascota y borra al adoptante sin otras adopciones")
    void eliminarAdopcion() throws Exception {
        // GIVEN
        Mascota mascota = nuevaMascota("Simba");
        Adoptante adoptante = nuevoAdoptante();
        int id = adopcionService.registrar(adoptante, mascota).getAdopcion().getId();

        // WHEN
        adopcionService.eliminar(id);

        // THEN
        assertThrows(AdopcionNoEncontradaException.class, () -> adopcionService.buscar(id));
        assertTrue(mascotaService.buscar(mascota.getId()).isDisponible());
        assertTrue(adoptanteDAO.buscarPorDni(adoptante.getDni()).isEmpty());
    }

    @Test
    @DisplayName("Si el adoptante tiene otra adopción, al eliminar una se conserva")
    void eliminarConservaAdoptanteConOtrasAdopciones() throws Exception {
        // GIVEN
        String dni = BaseDatosDePrueba.dniUnico();
        int primera = adopcionService.registrar(new Adoptante("Maria", dni, 40, "Calle 1"), nuevaMascota("A"))
                .getAdopcion().getId();
        adopcionService.registrar(new Adoptante("Maria", dni, 40, "Calle 1"), nuevaMascota("B"));

        // WHEN
        adopcionService.eliminar(primera);

        // THEN
        assertTrue(adoptanteDAO.buscarPorDni(dni).isPresent());
        assertEquals(1, adoptanteDAO.contarAdopciones(adoptanteDAO.buscarPorDni(dni).orElseThrow().getId()));
    }

    @Test
    @DisplayName("Eliminar una adopción inexistente lanza AdopcionNoEncontradaException")
    void eliminarInexistente() {
        // GIVEN
        int idInexistente = 999_999;

        // WHEN / THEN
        assertThrows(AdopcionNoEncontradaException.class, () -> adopcionService.eliminar(idInexistente));
    }

    @Test
    @DisplayName("Sin sesión de empleado no se puede eliminar")
    void eliminarSinSesion() throws Exception {
        // GIVEN
        int id = adopcionService.registrar(nuevoAdoptante(), nuevaMascota("Nala")).getAdopcion().getId();
        SesionEmpleado.getInstance().cerrar();

        // WHEN / THEN
        assertThrows(SesionNoIniciadaException.class, () -> adopcionService.eliminar(id));
    }

    @Test
    @DisplayName("El historial incluye las adopciones registradas")
    void historialIncluyeAdopciones() throws Exception {
        // GIVEN
        int id = adopcionService.registrar(nuevoAdoptante(), nuevaMascota("Kira")).getAdopcion().getId();

        // WHEN
        boolean presente = adopcionService.listarHistorial().stream().anyMatch(a -> a.getId() == id);

        // THEN
        assertTrue(presente);
    }
}
