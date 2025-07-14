package com.veterinaria.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Adopcion {
    protected Mascota mascota;
    protected Adoptante adoptante;
    protected Empleado empleado;
    protected List<String> pasosEjecutados = new ArrayList<>();

    public final void procesarAdopcion() throws DatosAdoptanteInvalidosException, MascotaNoRegistradaException, Exception {
        registrarDatosAdoptante();
        registrarDatosEmpleado();
        validarMascotaRegistrada();
        guardarDatosMascota();
        pasosEjecutados.addAll(pasosComunes());
        pasosEjecutados.addAll(pasosEspecificos());
        generarTicket();
    }

    protected void registrarDatosAdoptante() throws DatosAdoptanteInvalidosException {
        if (adoptante == null || adoptante.getNombre() == null || adoptante.getNombre().isEmpty() || adoptante.getDireccion() == null || adoptante.getDireccion().isEmpty() || adoptante.getEdad() < 0) {
            throw new DatosAdoptanteInvalidosException("Datos obligatorios del adoptante faltantes o incorrectos");
        }
        pasosEjecutados.add("Datos del adoptante registrados");
    }

    protected void registrarDatosEmpleado() {
        pasosEjecutados.add("Datos del empleado registrados");
    }

    protected void validarMascotaRegistrada() throws MascotaNoRegistradaException {
        if (!Veterinaria.getInstance().estaRegistrada(mascota)) {
            throw new MascotaNoRegistradaException("La mascota no pertenece a la veterinaria");
        }
        pasosEjecutados.add("Mascota verificada en la veterinaria");
    }

    protected void guardarDatosMascota() {
        pasosEjecutados.add("Datos de la mascota guardados");
    }

    protected List<String> pasosComunes() {
        List<String> pasos = new ArrayList<>();
        pasos.add("Generar ticket final");
        return pasos;
    }

    protected abstract List<String> pasosEspecificos();

    protected void generarTicket() {
        System.out.println("\n=== TICKET DE ADOPCIÓN ===");
        for (String paso : pasosEjecutados) {
            System.out.println("- " + paso);
        }
    }
} 