package com.veterinaria.service;

import java.util.List;
import com.veterinaria.model.*;
import com.veterinaria.repository.AdopcionRepository;

public class AdopcionService {
    private final AdopcionRepository adopcionRepository;

    public AdopcionService() {
        this.adopcionRepository = AdopcionRepository.getInstance();
    }

    public Ticket procesarAdopcion(Mascota mascota, Adoptante adoptante, Empleado empleado) {
        RegistroAdopcion adopcion = new RegistroAdopcion(mascota, adoptante, empleado);
        adopcionRepository.guardarAdopcion(adopcion);
        return new Ticket(adopcion);
    }

    public List<RegistroAdopcion> obtenerHistorialAdopciones() {
        return adopcionRepository.obtenerAdopciones();
    }
} 