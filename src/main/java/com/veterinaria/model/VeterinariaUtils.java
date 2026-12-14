package com.veterinaria.model;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

/** Consultas sobre colecciones de adopciones (streams + colecciones). */
public final class VeterinariaUtils {
    private VeterinariaUtils() {
    }

    public static List<Mascota> mascotasConCuidadosEspeciales(List<Adopcion> adopciones) {
        return adopciones.stream()
                .map(Adopcion::getMascota)
                .filter(m -> m.getEstado().requiereCuidadosEspeciales())
                .collect(Collectors.toList());
    }

    public static List<String> nombresDeAdoptantes(List<Adopcion> adopciones) {
        return adopciones.stream()
                .map(a -> a.getAdoptante().getNombre())
                .distinct()
                .collect(Collectors.toList());
    }

    /** Cantidad de adopciones por especie, ordenado alfabeticamente (TreeMap). */
    public static Map<String, Long> contarMascotasPorEspecie(List<Adopcion> adopciones) {
        return adopciones.stream()
                .collect(Collectors.groupingBy(a -> a.getMascota().getTipo(), TreeMap::new, Collectors.counting()));
    }

    public static List<Mascota> mascotasOrdenadasPorNombre(List<Adopcion> adopciones) {
        return adopciones.stream()
                .map(Adopcion::getMascota)
                .sorted(Comparator.comparing(Mascota::getNombre))
                .collect(Collectors.toList());
    }

    public static double promedioEdadAdoptantes(List<Adopcion> adopciones) {
        return adopciones.stream()
                .mapToInt(a -> a.getAdoptante().getEdad())
                .average()
                .orElse(0);
    }

    public static List<Adopcion> adopcionesRecientes(List<Adopcion> adopciones, int dias) {
        LocalDate limite = LocalDate.now().minusDays(dias);
        return adopciones.stream()
                .filter(a -> !a.getFecha().isBefore(limite))
                .collect(Collectors.toList());
    }
}
