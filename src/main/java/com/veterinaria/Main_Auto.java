package com.veterinaria;

import com.veterinaria.model.*;
import com.veterinaria.service.AdopcionService;
import java.time.LocalDate;

public class Main_Auto {
    public static void main(String[] args) {
        // Crear empleado
        Empleado empleado = new Empleado("Empleado Demo", "E001", "password");
        // Crear adoptante
        Adoptante adoptante = new Adoptante("Juan Perez", "DNI123", 30, "Calle Falsa 123");
        // Crear mascota
        Mascota mascota = new Perro("Firulais", LocalDate.of(2020, 5, 10), 12.5);
        // Procesar adopción
        AdopcionService adopcionService = new AdopcionService();
        Ticket ticket = adopcionService.procesarAdopcion(mascota, adoptante, empleado);
        // Mostrar ticket
        System.out.println(ticket);
        // Mostrar historial
        System.out.println("\n=== HISTORIAL DE ADOPCIONES ===");
        for (RegistroAdopcion adopcion : adopcionService.obtenerHistorialAdopciones()) {
            System.out.println("Adopción: " + adopcion.getMascota().getNombre() + " - " + adopcion.getAdoptante().getNombre());
        }
    }
} 