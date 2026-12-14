package com.veterinaria.controller;

import com.veterinaria.exception.AdopcionException;
import com.veterinaria.exception.DAOException;
import com.veterinaria.model.Mascota;
import com.veterinaria.service.MascotaService;
import com.veterinaria.view.MascotasPanel;
import com.veterinaria.view.PrincipalView;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class MascotaController implements Refrescable {
    private final PrincipalView ventana;
    private final MascotasPanel panel;
    private final MascotaService mascotaService;
    private final Runnable alCambiarDatos;

    public MascotaController(PrincipalView ventana, MascotaService mascotaService, Runnable alCambiarDatos) {
        this.ventana = ventana;
        this.panel = ventana.getMascotasPanel();
        this.mascotaService = mascotaService;
        this.alCambiarDatos = alCambiarDatos;

        panel.addRegistrarListener(e -> registrar());
        panel.addEliminarListener(e -> eliminar());
    }

    @Override
    public void refrescar() {
        try {
            panel.setMascotas(mascotaService.listarTodas());
        } catch (DAOException e) {
            ventana.mostrarError("No se pudieron cargar las mascotas: " + e.getMessage());
        }
    }

    private void registrar() {
        try {
            Mascota mascota = mascotaService.registrar(panel.getEspecie(), panel.getNombre(),
                    LocalDate.parse(panel.getFechaNacimiento()), Double.parseDouble(panel.getPeso()));
            panel.limpiarFormulario();
            alCambiarDatos.run();
            ventana.mostrarMensaje(mascota + " registrada y disponible para adopción.");
        } catch (NumberFormatException | DateTimeParseException e) {
            ventana.mostrarError("Revise los datos: fecha con formato AAAA-MM-DD y peso numérico");
        } catch (AdopcionException e) {
            ventana.mostrarError(e.getMessage());
        } catch (DAOException e) {
            ventana.mostrarError("Error de base de datos: " + e.getMessage());
        }
    }

    private void eliminar() {
        Mascota seleccionada = panel.getMascotaSeleccionada();
        if (seleccionada == null) {
            ventana.mostrarError("Seleccione una mascota de la tabla");
            return;
        }
        if (!ventana.confirmar("¿Eliminar a " + seleccionada + " del sistema?")) {
            return;
        }
        try {
            mascotaService.eliminar(seleccionada.getId());
            alCambiarDatos.run();
        } catch (AdopcionException e) {
            ventana.mostrarError(e.getMessage());
        } catch (DAOException e) {
            ventana.mostrarError("Error de base de datos: " + e.getMessage());
        }
    }
}
