package com.veterinaria.controller;

import com.veterinaria.exception.AutenticacionException;
import com.veterinaria.exception.DAOException;
import com.veterinaria.model.Empleado;
import com.veterinaria.service.EmpleadoService;
import com.veterinaria.view.LoginView;

public class LoginController {
    private final LoginView view;
    private final EmpleadoService empleadoService;
    private final Navegador navegador;

    public LoginController(LoginView view, EmpleadoService empleadoService, Navegador navegador) {
        this.view = view;
        this.empleadoService = empleadoService;
        this.navegador = navegador;
        this.view.addLoginListener(e -> iniciarSesion());
        this.view.addRegistrarListener(e -> registrarEmpleado());
    }

    private void iniciarSesion() {
        try {
            Empleado empleado = empleadoService.iniciarSesion(view.getUsuario(), view.getPassword());
            view.dispose();
            navegador.mostrarPrincipal(empleado);
        } catch (AutenticacionException e) {
            view.limpiarPassword();
            view.mostrarError(e.getMessage());
        } catch (DAOException e) {
            view.mostrarError("Error de base de datos: " + e.getMessage());
        }
    }

    private void registrarEmpleado() {
        String nombre = view.pedirNombreCompleto();
        if (nombre == null) {
            return; // cancelado
        }
        try {
            Empleado nuevo = empleadoService.registrar(nombre, view.getUsuario(), view.getPassword());
            view.mostrarMensaje("Empleado " + nuevo.getNombre() + " registrado. Ya puede ingresar.");
        } catch (AutenticacionException e) {
            view.mostrarError(e.getMessage());
        } catch (DAOException e) {
            view.mostrarError("Error de base de datos: " + e.getMessage());
        }
    }
}
