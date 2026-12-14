package com.veterinaria.model;

import java.time.LocalDate;

public class Perro extends MascotaBase {
    public Perro(String nombre, LocalDate fechaNacimiento, double peso) {
        super(nombre, fechaNacimiento, peso);
    }

    @Override
    public Especie getEspecie() {
        return Especie.PERRO;
    }

    @Override
    public String getRecomendacionesCuidado() {
        return "Paseos diarios, vacunas obligatorias al día, correa y chapita identificatoria.";
    }
}
