package com.veterinaria.controller;

import com.veterinaria.service.AdopcionService;
import com.veterinaria.service.EmpleadoService;
import com.veterinaria.service.MascotaService;
import com.veterinaria.view.PrincipalView;

import java.util.List;

public class PrincipalController {
    private final PrincipalView view;
    private final EmpleadoService empleadoService;
    private final Navegador navegador;
    private final List<Refrescable> pestanias;

    public PrincipalController(PrincipalView view, AdopcionService adopcionService, MascotaService mascotaService,
                               EmpleadoService empleadoService, Navegador navegador) {
        this.view = view;
        this.empleadoService = empleadoService;
        this.navegador = navegador;

        Runnable refrescarTodo = this::refrescarTodo;
        this.pestanias = List.of(
                new NuevaAdopcionController(view, adopcionService, mascotaService, refrescarTodo),
                new HistorialController(view, adopcionService, mascotaService, refrescarTodo),
                new MascotaController(view, mascotaService, refrescarTodo));

        view.addCerrarSesionListener(e -> cerrarSesion());
        view.addCambioPestaniaListener(e -> refrescarTodo());
        refrescarTodo();
    }

    private void refrescarTodo() {
        for (Refrescable pestania : pestanias) {
            pestania.refrescar();
        }
    }

    private void cerrarSesion() {
        if (view.confirmar("¿Desea cerrar la sesión?")) {
            empleadoService.cerrarSesion();
            view.dispose();
            navegador.mostrarLogin();
        }
    }
}
