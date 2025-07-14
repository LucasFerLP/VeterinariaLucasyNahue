package com.veterinaria.repository;

import com.veterinaria.model.RegistroAdopcion;
import java.util.ArrayList;
import java.util.List;

public class AdopcionRepository {
    private static AdopcionRepository instance;
    private final List<RegistroAdopcion> adopciones;

    private AdopcionRepository() {
        this.adopciones = new ArrayList<>();
    }

    public static AdopcionRepository getInstance() {
        if (instance == null) {
            instance = new AdopcionRepository();
        }
        return instance;
    }

    public void guardarAdopcion(RegistroAdopcion adopcion) {
        adopciones.add(adopcion);
    }

    public List<RegistroAdopcion> obtenerAdopciones() {
        return new ArrayList<>(adopciones);
    }
} 