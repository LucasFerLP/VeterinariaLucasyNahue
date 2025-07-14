package com.veterinaria.model;

import java.util.ArrayList;
import java.util.List;

public class AdopcionConejo extends Adopcion {
    public AdopcionConejo(Mascota mascota, Adoptante adoptante, Empleado empleado) {
        this.mascota = mascota;
        this.adoptante = adoptante;
        this.empleado = empleado;
    }

    @Override
    protected List<String> pasosEspecificos() {
        List<String> pasos = new ArrayList<>();
        pasos.add("Recomendar cuidados de jaula");
        pasos.add("Verificar alimentación especial");
        return pasos;
    }
} 