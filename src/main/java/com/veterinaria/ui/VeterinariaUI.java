package com.veterinaria.ui;

import com.veterinaria.model.*;
import com.veterinaria.service.AdopcionService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class VeterinariaUI {
    private final AdopcionService adopcionService;
    private final Scanner scanner;

    public VeterinariaUI() {
        this.adopcionService = new AdopcionService();
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            int opcion = leerOpcion();
            salir = procesarOpcion(opcion);
        }
        scanner.close();
    }

    private void mostrarMenu() {
        System.out.println("\n=== MENÚ PRINCIPAL ===");
        System.out.println("1. Registrar nueva adopción");
        System.out.println("2. Ver historial de adopciones");
        System.out.println("3. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private boolean procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                procesarNuevaAdopcion();
                return false;
            case 2:
                mostrarHistorialAdopciones();
                return false;
            case 3:
                return true;
            default:
                System.out.println("Opción inválida. Por favor, intente nuevamente.");
                return false;
        }
    }

    private void procesarNuevaAdopcion() {
        try {
            Empleado empleado = registrarEmpleado();
            Adoptante adoptante = registrarAdoptante();
            Mascota mascota = registrarMascota();

            Ticket ticket = adopcionService.procesarAdopcion(mascota, adoptante, empleado);
            System.out.println("\n" + ticket);
        } catch (Exception e) {
            System.out.println("Error al procesar la adopción: " + e.getMessage());
        }
    }

    private Empleado registrarEmpleado() {
        System.out.println("\n=== REGISTRO DE EMPLEADO ===");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("ID: ");
        String id = scanner.nextLine();
        return new Empleado(nombre, id, "password"); // Assuming a default password for now
    }

    private Adoptante registrarAdoptante() {
        System.out.println("\n=== REGISTRO DE ADOPTANTE ===");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("ID: ");
        String id = scanner.nextLine();
        System.out.print("Edad: ");
        int edad = Integer.parseInt(scanner.nextLine());
        System.out.print("Dirección: ");
        String direccion = scanner.nextLine();
        return new Adoptante(nombre, id, edad, direccion);
    }

    private Mascota registrarMascota() {
        System.out.println("\n=== REGISTRO DE MASCOTA ===");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Fecha de nacimiento (AAAA-MM-DD): ");
        LocalDate fechaNacimiento = LocalDate.parse(scanner.nextLine());
        System.out.print("Peso (kg): ");
        double peso = Double.parseDouble(scanner.nextLine());

        System.out.println("\nTipo de mascota:");
        System.out.println("1. Perro");
        System.out.println("2. Gato");
        System.out.println("3. Conejo");
        System.out.print("Seleccione una opción: ");
        int opcion = Integer.parseInt(scanner.nextLine());

        return switch (opcion) {
            case 1 -> new Perro(nombre, fechaNacimiento, peso);
            case 2 -> new Gato(nombre, fechaNacimiento, peso);
            case 3 -> new Conejo(nombre, fechaNacimiento, peso);
            default -> throw new IllegalArgumentException("Opción inválida");
        };
    }

    private void mostrarHistorialAdopciones() {
        List<RegistroAdopcion> adopciones = adopcionService.obtenerHistorialAdopciones();
        if (adopciones.isEmpty()) {
            System.out.println("\nNo hay adopciones registradas.");
            return;
        }

        System.out.println("\n=== HISTORIAL DE ADOPCIONES ===");
        for (RegistroAdopcion adopcion : adopciones) {
            System.out.println("\nAdopción realizada el: " + adopcion.getFechaAdopcion());
            System.out.println("Mascota: " + adopcion.getMascota().getNombre() + " (" + adopcion.getMascota().getTipo() + ")");
            System.out.println("Adoptante: " + adopcion.getAdoptante().getNombre());
            System.out.println("Empleado: " + adopcion.getEmpleado().getNombre());
        }
    }
} 