package com.veterinaria.model;

import java.util.ArrayList;
import java.util.List;

public class AdopcionPerro extends Adopcion {
    public AdopcionPerro(Mascota mascota, Adoptante adoptante, Empleado empleado) {
        this.mascota = mascota;
        this.adoptante = adoptante;
        this.empleado = empleado;
    }

    @Override
    protected List<String> pasosEspecificos() {
        List<String> pasos = new ArrayList<>();
        pasos.add("Verificar vacunas obligatorias del perro");
        pasos.add("Entregar correa y chapita identificatoria");
        return pasos;
    }
} 