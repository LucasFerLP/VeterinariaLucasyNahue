package com.veterinaria.model;

import java.time.LocalDate;

public class Gato extends MascotaBase {
    public Gato(String nombre, LocalDate fechaNacimiento, double peso) {
        super(nombre, fechaNacimiento, peso);
    }

    @Override
    public Especie getEspecie() {
        return Especie.GATO;
    }

    @Override
    public String getRecomendacionesCuidado() {
        return "Arenero limpio, rascador, desparasitación y vacunas al día.";
    }
}
