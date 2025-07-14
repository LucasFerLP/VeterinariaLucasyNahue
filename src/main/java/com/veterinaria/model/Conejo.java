package com.veterinaria.model;

import java.time.LocalDate;

public class Conejo extends MascotaBase {
    public Conejo(String nombre, LocalDate fechaNacimiento, double peso) {
        super(nombre, fechaNacimiento, peso);
    }

    @Override
    public String getTipo() {
        return "Conejo";
    }
} 