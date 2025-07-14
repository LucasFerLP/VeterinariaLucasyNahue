package com.veterinaria.model;

import java.util.ArrayList;
import java.util.List;

public class AdopcionGato extends Adopcion {
    public AdopcionGato(Mascota mascota, Adoptante adoptante, Empleado empleado) {
        this.mascota = mascota;
        this.adoptante = adoptante;
        this.empleado = empleado;
    }

    @Override
    protected List<String> pasosEspecificos() {
        List<String> pasos = new ArrayList<>();
        pasos.add("Comprobar si es necesario entregar arenero");
        pasos.add("Verificar vacunas y desparasitación");
        return pasos;
    }
} 