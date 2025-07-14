package com.veterinaria.dao;

import java.time.LocalDate;
import java.util.List;

public class TestAdopcionDAO {
    public static void main(String[] args) {
        AdopcionDAO adopcionDAO = new AdopcionDAO();

        // Registrar una adopción (IDs de ejemplo)
        boolean registrada = adopcionDAO.registrarAdopcion(1, 1, 1, LocalDate.now());
        System.out.println("Adopción registrada: " + registrada);

        // Obtener todas las adopciones
        List<String> adopciones = adopcionDAO.obtenerAdopciones();
        System.out.println("Adopciones:");
        for (String a : adopciones) {
            System.out.println(a);
        }
    }
} 