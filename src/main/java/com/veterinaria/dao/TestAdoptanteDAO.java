package com.veterinaria.dao;

import com.veterinaria.model.Adoptante;

public class TestAdoptanteDAO {
    public static void main(String[] args) {
        AdoptanteDAO adoptanteDAO = new AdoptanteDAO();

        // Registrar un nuevo adoptante
        Adoptante nuevo = new Adoptante("Maria Lopez", "12345678A", 28, "Calle Siempre Viva 742");
        boolean registrado = adoptanteDAO.registrarAdoptante(nuevo);
        System.out.println("Adoptante registrado: " + registrado);

        // Intentar buscar adoptante
        Adoptante encontrado = adoptanteDAO.buscarPorNombreYDireccion("Maria Lopez", "Calle Siempre Viva 742");
        if (encontrado != null) {
            System.out.println("Adoptante encontrado: " + encontrado.getNombre() + ", " + encontrado.getDireccion());
        } else {
            System.out.println("Adoptante no encontrado");
        }
    }
} 