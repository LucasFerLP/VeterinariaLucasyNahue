package com.veterinaria.model;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class VeterinariaUtils {
    // Mascotas que requieren cuidados especiales
    public static List<Mascota> mascotasConCuidadosEspeciales(List<RegistroAdopcion> adopciones) {
        return adopciones.stream()
                .map(RegistroAdopcion::getMascota)
                .filter(m -> m.getEstado().requiereCuidadosEspeciales())
                .collect(Collectors.toList());
    }

    // adoptantes
    public static List<String> nombresDeAdoptantes(List<RegistroAdopcion> adopciones) {
        return adopciones.stream()
                .map(a -> a.getAdoptante().getNombre())
                .distinct()
                .collect(Collectors.toList());
    }

    // mascotas por especie
    public static Map<String, Long> contarMascotasPorEspecie(List<RegistroAdopcion> adopciones) {
        return adopciones.stream()
                .collect(Collectors.groupingBy(a -> a.getMascota().getTipo(), Collectors.counting()));
    }

    // listo las mascotas
    public static List<Mascota> mascotasOrdenadasPorNombre(List<RegistroAdopcion> adopciones) {
        return adopciones.stream()
                .map(RegistroAdopcion::getMascota)
                .sorted(Comparator.comparing(Mascota::getNombre))
                .collect(Collectors.toList());
    }

    // mascotas por peso mínimo
    public static List<Mascota> mascotasPorPesoMinimo(List<RegistroAdopcion> adopciones, double pesoMin) {
        return adopciones.stream()
                .map(RegistroAdopcion::getMascota)
                .filter(m -> m.getPeso() > pesoMin)
                .collect(Collectors.toList());
    }

    // junto los nombres de todas las mascotas
    public static String concatenarNombresMascotas(List<RegistroAdopcion> adopciones) {
        return adopciones.stream()
                .map(a -> a.getMascota().getNombre())
                .collect(Collectors.joining(", "));
    }

    // Promedio de edades 
    public static double promedioEdadAdoptantes(List<RegistroAdopcion> adopciones) {
        return adopciones.stream()
                .mapToInt(a -> a.getAdoptante().getEdad())
                .average()
                .orElse(0);
    }

    // Filtro adopciones   (últimos 30 días)
    public static List<RegistroAdopcion> adopcionesRecientes(List<RegistroAdopcion> adopciones) {
        LocalDateTime hace30Dias = LocalDateTime.now().minusDays(30);
        return adopciones.stream()
                .filter(a -> a.getFechaAdopcion().isAfter(hace30Dias))
                .collect(Collectors.toList());
    }

    // 9. Transformar mascotas a resumen (nombre y especie)
    public static List<String> resumenMascotas(List<RegistroAdopcion> adopciones) {
        return adopciones.stream()
                .map(a -> "Nombre: " + a.getMascota().getNombre() + ", Especie: " + a.getMascota().getTipo())
                .collect(Collectors.toList());
    }

    //  Verifico si hay alguna adopción sin mascota 
    public static boolean existeAdopcionSinMascota(List<RegistroAdopcion> adopciones) {
        return adopciones.stream().anyMatch(a -> a.getMascota() == null);
    }
} 