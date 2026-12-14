package com.veterinaria.model;

import java.time.LocalDate;

public class Conejo extends MascotaBase {
    public Conejo(String nombre, LocalDate fechaNacimiento, double peso) {
        super(nombre, fechaNacimiento, peso);
    }

    @Override
    public Especie getEspecie() {
        return Especie.CONEJO;
    }

    @Override
    public String getRecomendacionesCuidado() {
        return "Jaula amplia, heno ilimitado, alimentación especial y control dental.";
    }
}
