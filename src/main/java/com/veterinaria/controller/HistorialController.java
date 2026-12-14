package com.veterinaria.controller;

import com.veterinaria.exception.AdopcionException;
import com.veterinaria.exception.DAOException;
import com.veterinaria.model.Adopcion;
import com.veterinaria.model.Adoptante;
import com.veterinaria.model.Mascota;
import com.veterinaria.service.AdopcionService;
import com.veterinaria.service.MascotaService;
import com.veterinaria.view.EditarAdopcionDialog;
import com.veterinaria.view.HistorialPanel;
import com.veterinaria.view.PrincipalView;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Historial de adopciones: listado, modificacion y eliminacion. */
public class HistorialController implements Refrescable {
    private final PrincipalView ventana;
    private final HistorialPanel panel;
    private final AdopcionService adopcionService;
    private final MascotaService mascotaService;
    private final Runnable alCambiarDatos;

    public HistorialController(PrincipalView ventana, AdopcionService adopcionService,
                               MascotaService mascotaService, Runnable alCambiarDatos) {
        this.ventana = ventana;
        this.panel = ventana.getHistorialPanel();
        this.adopcionService = adopcionService;
        this.mascotaService = mascotaService;
        this.alCambiarDatos = alCambiarDatos;

        panel.addModificarListener(e -> modificar());
        panel.addEliminarListener(e -> eliminar());
        panel.addActualizarListener(e -> refrescar());
    }

    @Override
    public void refrescar() {
        try {
            List<Adopcion> historial = adopcionService.listarHistorial();
            panel.setAdopciones(historial);
            panel.setResumen(armarResumen(historial));
        } catch (DAOException e) {
            ventana.mostrarError("No se pudo cargar el historial: " + e.getMessage());
        }
    }

    private void modificar() {
        Adopcion seleccionada = panel.getAdopcionSeleccionada();
        if (seleccionada == null) {
            ventana.mostrarError("Seleccione una adopción de la tabla");
            return;
        }
        try {
            // La mascota actual mas las disponibles son las opciones validas.
            List<Mascota> opciones = new ArrayList<>();
            opciones.add(seleccionada.getMascota());
            opciones.addAll(mascotaService.listarDisponibles());

            EditarAdopcionDialog dialogo = new EditarAdopcionDialog(ventana, seleccionada, opciones);
            while (dialogo.mostrar()) {
                if (guardarCambios(seleccionada, dialogo)) {
                    break;
                }
            }
            dialogo.dispose();
        } catch (DAOException e) {
            ventana.mostrarError("Error de base de datos: " + e.getMessage());
        }
    }

    /** @return true si se guardo; false si hubo un error de datos y hay que volver a mostrar el dialogo. */
    private boolean guardarCambios(Adopcion original, EditarAdopcionDialog dialogo) {
        try {
            Adoptante adoptante = new Adoptante(dialogo.getNombre(), original.getAdoptante().getDni(),
                    Integer.parseInt(dialogo.getEdad()), dialogo.getDireccion());
            adoptante.setId(original.getAdoptante().getId());

            Adopcion modificada = new Adopcion(original.getEmpleado(), adoptante, dialogo.getMascota(),
                    LocalDate.parse(dialogo.getFecha()));
            modificada.setId(original.getId());

            adopcionService.modificar(modificada);
            alCambiarDatos.run();
            ventana.mostrarMensaje("Adopción N° " + original.getId() + " modificada correctamente.");
            return true;
        } catch (NumberFormatException | DateTimeParseException e) {
            ventana.mostrarError("Revise los datos: la edad debe ser un número y la fecha tener formato AAAA-MM-DD");
        } catch (AdopcionException e) {
            ventana.mostrarError(e.getMessage());
        } catch (DAOException e) {
            ventana.mostrarError("Error de base de datos: " + e.getMessage());
        }
        return false;
    }

    private void eliminar() {
        Adopcion seleccionada = panel.getAdopcionSeleccionada();
        if (seleccionada == null) {
            ventana.mostrarError("Seleccione una adopción de la tabla");
            return;
        }
        String mensaje = "¿Eliminar la adopción N° " + seleccionada.getId() + " de "
                + seleccionada.getMascota().getNombre() + " por " + seleccionada.getAdoptante().getNombre() + "?\n"
                + "La mascota volverá a estar disponible para adopción.";
        if (!ventana.confirmar(mensaje)) {
            return;
        }
        try {
            adopcionService.eliminar(seleccionada.getId());
            alCambiarDatos.run();
            ventana.mostrarMensaje("Adopción eliminada.");
        } catch (AdopcionException e) {
            ventana.mostrarError(e.getMessage());
        } catch (DAOException e) {
            ventana.mostrarError("Error de base de datos: " + e.getMessage());
        }
    }

    private String armarResumen(List<Adopcion> historial) {
        StringBuilder sb = new StringBuilder("Total: " + historial.size());
        for (Map.Entry<String, Long> entrada : adopcionService.resumenPorEspecie(historial).entrySet()) {
            sb.append("   |   ").append(entrada.getKey()).append(": ").append(entrada.getValue());
        }
        return sb.toString();
    }
}
