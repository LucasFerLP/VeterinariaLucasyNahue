package com.veterinaria;

import com.veterinaria.model.*;
import com.veterinaria.service.AdopcionService;
import java.time.LocalDate;

public class VeterinariaApp {
    public static void run() {
        // Crear empleado
        Empleado empleado = new Empleado("Empleado Demo", "E001", "password");
        // Crear adoptante válido
        Adoptante adoptante = new Adoptante("Edison Gagani", "DNI40513850", 30, "Calle Falsa 123");
        // Crear adoptante inválido (sin nombre)
        Adoptante adoptanteInvalido = new Adoptante("", "DNI999", 25, "Sin Dirección");
        // Crear mascotas
        Mascota perro = new Perro("Firulais", LocalDate.of(2020, 5, 10), 12.5);
        Mascota gato = new Gato("Changui", LocalDate.of(2021, 3, 15), 4.2);
        Mascota conejo = new Conejo("Bunny", LocalDate.of(2022, 7, 1), 2.1);
        Mascota noRegistrada = new Perro("Rocky", LocalDate.of(2019, 8, 20), 15.0);

        // Registrar mascotas en la veterinaria
        Veterinaria veterinaria = Veterinaria.getInstance();
        veterinaria.registrarMascota(perro);
        veterinaria.registrarMascota(gato);
        veterinaria.registrarMascota(conejo);
        // (noRegistrada no se registra)

        // Mostrar estado inicial y comportamiento del perro
        System.out.println("\n--- Estado inicial de la mascota (Perro) ---");
        ((MascotaBase)perro).mensajeEstado();
        ((MascotaBase)perro).mostrarRecomendaciones();
        System.out.println("¿Quiere jugar? " + ((MascotaBase)perro).quiereJugar());

        //  Cuidados Especiales
        ((MascotaBase)perro).setEstado(new EstadoRequiereCuidadosEspeciales());
        System.out.println("\n--- Estado cambiado a Requiere Cuidados Especiales ---");
        ((MascotaBase)perro).mensajeEstado();
        ((MascotaBase)perro).mostrarRecomendaciones();
        System.out.println("¿Quiere jugar? " + ((MascotaBase)perro).quiereJugar());

        // Cambiar a estado En Observación
        EmailSenderI emailSender = new EmailSender();
        ((MascotaBase)perro).setEstado(new EstadoEnObservacion(emailSender));
        System.out.println("\n--- Estado cambiado a En Observación ---");
        ((MascotaBase)perro).mensajeEstado();
        ((MascotaBase)perro).mostrarRecomendaciones();
        System.out.println("¿Quiere jugar? " + ((MascotaBase)perro).quiereJugar());
        // Simular cambio de temperatura
        ((MascotaBase)perro).notificarCambioTemperatura(39.5);

        // Procesar adopción y mostrar ticket
        AdopcionService adopcionService = new AdopcionService();
        Ticket ticket = adopcionService.procesarAdopcion(perro, adoptante, empleado);
        System.out.println(ticket);
        // Mostrar historial
        System.out.println("\n=== HISTORIAL DE ADOPCIONES ===");
        for (RegistroAdopcion adopcion : adopcionService.obtenerHistorialAdopciones()) {
            System.out.println("Adopción: " + adopcion.getMascota().getNombre() + " - " + adopcion.getAdoptante().getNombre());
        }

        // Ejemplo de Template Method para adopción de perro
        System.out.println("\n--- Proceso de adopción de un perro (Template Method) ---");
        Adopcion adopcionPerro = new AdopcionPerro(perro, adoptante, empleado);
        try {
            adopcionPerro.procesarAdopcion();
        } catch (DatosAdoptanteInvalidosException e) {
            System.out.println("[ERROR] " + e.getMessage());
        } catch (MascotaNoRegistradaException e) {
            System.out.println("[ERROR] " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error en la adopción: " + e.getMessage());
        }

        // Ejemplo de Template Method para adopción de gato con adoptante inválido
        System.out.println("\n--- Proceso de adopción de un gato (Template Method, adoptante inválido) ---");
        Adopcion adopcionGato = new AdopcionGato(gato, adoptanteInvalido, empleado);
        try {
            adopcionGato.procesarAdopcion();
        } catch (DatosAdoptanteInvalidosException e) {
            System.out.println("[ERROR] " + e.getMessage());
        } catch (MascotaNoRegistradaException e) {
            System.out.println("[ERROR] " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error en la adopción: " + e.getMessage());
        }

        // Ejemplo de Template Method para adopción de conejo
        System.out.println("\n--- Proceso de adopción de un conejo (Template Method) ---");
        Adopcion adopcionConejo = new AdopcionConejo(conejo, adoptante, empleado);
        try {
            adopcionConejo.procesarAdopcion();
        } catch (DatosAdoptanteInvalidosException e) {
            System.out.println("[ERROR] " + e.getMessage());
        } catch (MascotaNoRegistradaException e) {
            System.out.println("[ERROR] " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error en la adopción: " + e.getMessage());
        }

        // Ejemplo de Template Method para adopción de mascota NO registrada
        System.out.println("\n--- Proceso de adopción de una mascota NO registrada (Template Method) ---");
        Adopcion adopcionNoRegistrada = new AdopcionPerro(noRegistrada, adoptante, empleado);
        try {
            adopcionNoRegistrada.procesarAdopcion();
        } catch (DatosAdoptanteInvalidosException e) {
            System.out.println("[ERROR] " + e.getMessage());
        } catch (MascotaNoRegistradaException e) {
            System.out.println("[ERROR] " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error en la adopción: " + e.getMessage());
        }

        // Ejemplo de uso del Contenedor genérico
        System.out.println("\n--- Ejemplo de Contenedor Genérico ---");
        Contenedor<Mascota> contenedorMascota = new Contenedor<>();
        contenedorMascota.agregar(perro);
        System.out.println("Contenedor vacío? " + contenedorMascota.esVacio());
        System.out.println("Contiene mascota? " + contenedorMascota.esMascota());
        System.out.println("Contiene cosa? " + contenedorMascota.esCosa());
        System.out.println("Mascota en el contenedor: " + contenedorMascota.obtener().getNombre());

        Contenedor<Cosa> contenedorCosa = new Contenedor<>();
        contenedorCosa.agregar(new Cosa("Juguete"));
        System.out.println("Contenedor vacío? " + contenedorCosa.esVacio());
        System.out.println("Contiene mascota? " + contenedorCosa.esMascota());
        System.out.println("Contiene cosa? " + contenedorCosa.esCosa());
        System.out.println("Cosa en el contenedor: " + contenedorCosa.obtener().getNombre());

        // Operaciones de colecciones
        System.out.println("\n--- Operaciones de Colecciones ---");
        var historial = adopcionService.obtenerHistorialAdopciones();

        System.out.println("Mascotas con cuidados especiales:");
        for (Mascota m : VeterinariaUtils.mascotasConCuidadosEspeciales(historial)) {
            System.out.println("- " + m.getNombre());
        }

        System.out.println("\nNombres de adoptantes:");
        for (String nombre : VeterinariaUtils.nombresDeAdoptantes(historial)) {
            System.out.println("- " + nombre);
        }

        System.out.println("\nCantidad de mascotas por especie:");
        VeterinariaUtils.contarMascotasPorEspecie(historial).forEach((tipo, cant) ->
            System.out.println(tipo + ": " + cant)
        );

        System.out.println("\nMascotas ordenadas por nombre:");
        for (Mascota m : VeterinariaUtils.mascotasOrdenadasPorNombre(historial)) {
            System.out.println("- " + m.getNombre());
        }

        System.out.println("\nMascotas con peso mayor a 5kg:");
        for (Mascota m : VeterinariaUtils.mascotasPorPesoMinimo(historial, 5)) {
            System.out.println("- " + m.getNombre() + " (" + m.getPeso() + "kg)");
        }

        System.out.println("\nNombres de todas las mascotas (concatenado):");
        System.out.println(VeterinariaUtils.concatenarNombresMascotas(historial));

        System.out.println("\nPromedio de edad de adoptantes:");
        System.out.println(VeterinariaUtils.promedioEdadAdoptantes(historial));

        System.out.println("\nAdopciones realizadas en los últimos 30 días:");
        for (RegistroAdopcion a : VeterinariaUtils.adopcionesRecientes(historial)) {
            System.out.println("- " + a.getMascota().getNombre() + " (" + a.getFechaAdopcion() + ")");
        }

        System.out.println("\nResumen de mascotas:");
        for (String resumen : VeterinariaUtils.resumenMascotas(historial)) {
            System.out.println(resumen);
        }

        System.out.println("\n¿Existe alguna adopción sin mascota asociada?: " + VeterinariaUtils.existeAdopcionSinMascota(historial));

        // Ejemplo de alerta por temperatura (envío de email)
        System.out.println("\n--- Ejemplo de alerta por temperatura (envío de email) ---");
        Mascota mascotaAlerta = new Perro("MAX", LocalDate.of(2021, 1, 1), 8.0);
        EmailSenderI emailSenderEjemplo = new EmailSender();
        ((MascotaBase)mascotaAlerta).setEstado(new EstadoEnObservacion(emailSenderEjemplo));
        // Simular temperatura baja
        ((MascotaBase)mascotaAlerta).notificarCambioTemperatura(36.5);
        // Simular temperatura alta
        ((MascotaBase)mascotaAlerta).notificarCambioTemperatura(41.5);
    }
} 