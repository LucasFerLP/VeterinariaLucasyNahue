package com.veterinaria.model;

import java.time.LocalDate;

public class Gato extends MascotaBase {
    public Gato(String nombre, LocalDate fechaNacimiento, double peso) {
        super(nombre, fechaNacimiento, peso);
    }

    @Override
    public String getTipo() {
        return "Gato";
    }
} 