package com.veterinaria.controller;

import com.veterinaria.exception.AdopcionException;
import com.veterinaria.exception.DAOException;
import com.veterinaria.model.Adoptante;
import com.veterinaria.model.Mascota;
import com.veterinaria.model.Ticket;
import com.veterinaria.service.AdopcionService;
import com.veterinaria.service.MascotaService;
import com.veterinaria.view.NuevaAdopcionPanel;
import com.veterinaria.view.PrincipalView;

public class NuevaAdopcionController implements Refrescable {
    private final PrincipalView ventana;
    private final NuevaAdopcionPanel panel;
    private final AdopcionService adopcionService;
    private final MascotaService mascotaService;
    private final Runnable alCambiarDatos;

    public NuevaAdopcionController(PrincipalView ventana, AdopcionService adopcionService,
                                   MascotaService mascotaService, Runnable alCambiarDatos) {
        this.ventana = ventana;
        this.panel = ventana.getNuevaAdopcionPanel();
        this.adopcionService = adopcionService;
        this.mascotaService = mascotaService;
        this.alCambiarDatos = alCambiarDatos;

        panel.addRegistrarListener(e -> registrar());
        panel.addLimpiarListener(e -> panel.limpiarFormulario());
        panel.addMascotaSeleccionadaListener(e -> mostrarRecomendaciones());
    }

    @Override
    public void refrescar() {
        try {
            panel.setMascotasDisponibles(mascotaService.listarDisponibles());
            mostrarRecomendaciones();
        } catch (DAOException e) {
            ventana.mostrarError("No se pudieron cargar las mascotas: " + e.getMessage());
        }
    }

    private void registrar() {
        try {
            int edad = Integer.parseInt(panel.getEdad());
            Adoptante adoptante = new Adoptante(panel.getNombre(), panel.getDni(), edad, panel.getDireccion());
            Ticket ticket = adopcionService.registrar(adoptante, panel.getMascotaSeleccionada());

            panel.mostrarTicket(ticket.toString());
            panel.limpiarFormulario();
            alCambiarDatos.run();
            ventana.mostrarMensaje("¡Adopción N° " + ticket.getAdopcion().getId() + " registrada con éxito!");
        } catch (NumberFormatException e) {
            ventana.mostrarError("La edad debe ser un número entero");
        } catch (AdopcionException e) {
            ventana.mostrarError(e.getMessage());
        } catch (DAOException e) {
            ventana.mostrarError("Error de base de datos: " + e.getMessage());
        }
    }

    private void mostrarRecomendaciones() {
        Mascota mascota = panel.getMascotaSeleccionada();
        panel.mostrarRecomendaciones(mascota == null
                ? "No hay mascotas disponibles. Registre una en la pestaña Mascotas."
                : mascota.getRecomendacionesCuidado());
    }
}
