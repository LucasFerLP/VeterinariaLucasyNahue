package com.veterinaria.model;

import java.util.HashSet;
import java.util.Set;

public class Veterinaria {
    private static Veterinaria instance;
    private final Set<Mascota> mascotasRegistradas;

    private Veterinaria() {
        this.mascotasRegistradas = new HashSet<>();
    }

    public static Veterinaria getInstance() {
        if (instance == null) {
            instance = new Veterinaria();
        }
        return instance;
    }

    public void registrarMascota(Mascota mascota) {
        mascotasRegistradas.add(mascota);
    }

    public boolean estaRegistrada(Mascota mascota) {
        return mascotasRegistradas.contains(mascota);
    }
} 