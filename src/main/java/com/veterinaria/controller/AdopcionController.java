package com.veterinaria.controller;

import com.veterinaria.dao.AdoptanteDAO;
import com.veterinaria.dao.MascotaDAO;
import com.veterinaria.dao.AdopcionDAO;
import com.veterinaria.model.Adoptante;
import com.veterinaria.model.Perro;
import com.veterinaria.model.Empleado;
import com.veterinaria.view.AdopcionView;
import com.veterinaria.view.LoginView;
import com.veterinaria.controller.LoginController;
import com.veterinaria.dao.EmpleadoDAO;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

public class AdopcionController {
    private AdopcionView view;
    private AdoptanteDAO adoptanteDAO;
    private MascotaDAO mascotaDAO;
    private AdopcionDAO adopcionDAO;
    private Empleado empleadoLogueado;

    public AdopcionController(AdopcionView view, AdoptanteDAO adoptanteDAO, MascotaDAO mascotaDAO, AdopcionDAO adopcionDAO, Empleado empleadoLogueado) {
        this.view = view;
        this.adoptanteDAO = adoptanteDAO;
        this.mascotaDAO = mascotaDAO;
        this.adopcionDAO = adopcionDAO;
        this.empleadoLogueado = empleadoLogueado;
        this.view.addRegistrarListener(new RegistrarListener());
        this.view.addCerrarSesionListener(new CerrarSesionListener());
    }

    class RegistrarListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                Adoptante adoptante = new Adoptante(
                        view.getNombreAdoptante(),
                        view.getDniAdoptante(),
                        view.getEdadAdoptante(),
                        view.getDireccionAdoptante()
                );
                adoptanteDAO.registrarAdoptante(adoptante);

                Perro mascota = new Perro(
                        view.getNombreMascota(),
                        LocalDate.parse(view.getFechaNacMascota()),
                        view.getPesoMascota()
                );
                mascotaDAO.registrarMascota(mascota);

                view.mostrarRecomendaciones("Recomendaciones para " + view.getEspecieMascota() + ": amor, cuidado y visitas al veterinario.");

                boolean registrada = adopcionDAO.registrarAdopcion(
                        empleadoLogueado.getId(), 1, 1, LocalDate.now()
                );
                if (registrada) {
                    StringBuilder ticket = new StringBuilder();
                    ticket.append("--- TICKET DE ADOPCIÓN ---\n");
                    ticket.append("Empleado: ").append(empleadoLogueado.getNombre()).append(" (Usuario: ").append(empleadoLogueado.getUsuario()).append(")\n");
                    ticket.append("Adoptante: ").append(adoptante.getNombre()).append(" (DNI: ").append(adoptante.getDni()).append(", Edad: ").append(adoptante.getEdad()).append(", Dirección: ").append(adoptante.getDireccion()).append(")\n");
                    ticket.append("Mascota: ").append(mascota.getNombre()).append(" (Especie: ").append(view.getEspecieMascota()).append(", Fecha Nac: ").append(view.getFechaNacMascota()).append(", Peso: ").append(mascota.getPeso()).append("kg)\n");
                    ticket.append("Fecha de adopción: ").append(java.time.LocalDate.now()).append("\n");
                    view.mostrarTicket(ticket.toString());
                } else {
                    view.mostrarMensaje("No se pudo registrar la adopción.");
                }
            } catch (Exception ex) {
                view.mostrarMensaje("Error en los datos: " + ex.getMessage());
            }
        }
    }

    class CerrarSesionListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            view.setVisible(false);
            LoginView loginView = new LoginView();
            new LoginController(loginView, new EmpleadoDAO());
            loginView.setVisible(true);
        }
    }
} 