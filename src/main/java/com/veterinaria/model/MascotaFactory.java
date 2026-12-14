package com.veterinaria.model;

import java.time.LocalDate;
import java.util.EnumMap;
import java.util.Map;

/**
 * Factory Method: crea la subclase concreta de Mascota segun la especie.
 * Cada especie tiene registrado su constructor, asi no hace falta preguntar
 * por el tipo: cada especie ya sabe como construirse.
 */
public final class MascotaFactory {

    /** Firma comun de los constructores Perro::new, Gato::new y Conejo::new. */
    @FunctionalInterface
    private interface CreadorMascota {
        Mascota crear(String nombre, LocalDate fechaNacimiento, double peso);
    }

    private static final Map<Especie, CreadorMascota> CREADORES = new EnumMap<>(Especie.class);

    static {
        CREADORES.put(Especie.PERRO, Perro::new);
        CREADORES.put(Especie.GATO, Gato::new);
        CREADORES.put(Especie.CONEJO, Conejo::new);
    }

    private MascotaFactory() {
    }

    public static Mascota crear(Especie especie, String nombre, LocalDate fechaNacimiento, double peso) {
        CreadorMascota creador = CREADORES.get(especie);
        if (creador == null) {
            throw new IllegalArgumentException("Especie no soportada: " + especie);
        }
        return creador.crear(nombre, fechaNacimiento, peso);
    }
}
