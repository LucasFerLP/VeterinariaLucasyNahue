package com.veterinaria.dao;

import com.veterinaria.model.Perro;
import java.time.LocalDate;

public class TestMascotaDAO {
    public static void main(String[] args) {
        MascotaDAO mascotaDAO = new MascotaDAO();

        // Registrar una nueva mascota (Perro)
        Perro nueva = new Perro("Firulais", LocalDate.of(2020, 5, 10), 12.5);
        boolean registrado = mascotaDAO.registrarMascota(nueva);
        System.out.println("Mascota registrada: " + registrado);

        // Intentar buscar mascota
        Perro encontrada = mascotaDAO.buscarPorNombreYEspecie("Firulais", "Perro");
        if (encontrada != null) {
            System.out.println("Mascota encontrada: " + encontrada.getNombre() + ", " + encontrada.getTipo());
        } else {
            System.out.println("Mascota no encontrada");
        }
    }
} 