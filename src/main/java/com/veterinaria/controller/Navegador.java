package com.veterinaria.controller;

import com.veterinaria.model.Empleado;
import com.veterinaria.service.AdopcionService;
import com.veterinaria.service.EmpleadoService;
import com.veterinaria.service.MascotaService;
import com.veterinaria.view.LoginView;
import com.veterinaria.view.PrincipalView;

public class Navegador {
    private final EmpleadoService empleadoService;
    private final AdopcionService adopcionService;
    private final MascotaService mascotaService;

    public Navegador(EmpleadoService empleadoService, AdopcionService adopcionService, MascotaService mascotaService) {
        this.empleadoService = empleadoService;
        this.adopcionService = adopcionService;
        this.mascotaService = mascotaService;
    }

    public void mostrarLogin() {
        LoginView view = new LoginView();
        new LoginController(view, empleadoService, this);
        view.setVisible(true);
    }

    public void mostrarPrincipal(Empleado empleado) {
        PrincipalView view = new PrincipalView();
        view.setEmpleado(empleado.getNombre(), empleado.getUsuario());
        new PrincipalController(view, adopcionService, mascotaService, empleadoService, this);
        view.setVisible(true);
    }
}
