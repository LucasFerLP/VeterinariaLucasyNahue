package com.veterinaria.proceso;

import com.veterinaria.exception.AdopcionException;
import com.veterinaria.model.Adopcion;
import com.veterinaria.model.Especie;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/**
 * Template Method: define el esqueleto fijo del proceso de adopcion.
 * Las subclases solo aportan los pasos especificos de cada especie.
 */
public abstract class ProcesoAdopcion {
    private final Adopcion adopcion;

    protected ProcesoAdopcion(Adopcion adopcion) {
        this.adopcion = adopcion;
    }

    /** Cada especie tiene registrado el constructor de su proceso concreto. */
    private static final Map<Especie, Function<Adopcion, ProcesoAdopcion>> PROCESOS = new EnumMap<>(Especie.class);

    static {
        PROCESOS.put(Especie.PERRO, ProcesoAdopcionPerro::new);
        PROCESOS.put(Especie.GATO, ProcesoAdopcionGato::new);
        PROCESOS.put(Especie.CONEJO, ProcesoAdopcionConejo::new);
    }

    /** Crea el proceso concreto segun la especie de la mascota (busqueda en el mapa). */
    public static ProcesoAdopcion para(Adopcion adopcion) {
        Function<Adopcion, ProcesoAdopcion> constructor = PROCESOS.get(adopcion.getMascota().getEspecie());
        if (constructor == null) {
            throw new IllegalArgumentException("Especie no soportada");
        }
        return constructor.apply(adopcion);
    }

    /** Metodo plantilla: final para que ninguna subclase altere el orden de los pasos. */
    public final List<String> procesar() throws AdopcionException {
        List<String> pasos = new ArrayList<>();

        ValidadorAdopcion.validarEmpleado(adopcion.getEmpleado());
        pasos.add("Empleado verificado: " + adopcion.getEmpleado().getNombre());

        ValidadorAdopcion.validarAdoptante(adopcion.getAdoptante());
        pasos.add("Datos del adoptante validados");

        ValidadorAdopcion.validarMascotaDisponible(adopcion.getMascota());
        pasos.add("Mascota registrada y disponible");

        ValidadorAdopcion.validarFecha(adopcion.getFecha());

        pasos.addAll(pasosEspecificos());
        pasos.add("Ticket de adopción generado");
        return pasos;
    }

    protected Adopcion getAdopcion() {
        return adopcion;
    }

    protected abstract List<String> pasosEspecificos();
}
