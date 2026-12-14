package com.veterinaria.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/** Comprobante que se entrega al finalizar una adopcion. */
public class Ticket {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final Adopcion adopcion;
    private final List<String> pasos;
    private final LocalDateTime fechaEmision;

    public Ticket(Adopcion adopcion, List<String> pasos) {
        this.adopcion = adopcion;
        this.pasos = new ArrayList<>(pasos);
        this.fechaEmision = LocalDateTime.now();
    }

    public Adopcion getAdopcion() {
        return adopcion;
    }

    public List<String> getPasos() {
        return new ArrayList<>(pasos);
    }

    @Override
    public String toString() {
        Adoptante adoptante = adopcion.getAdoptante();
        Mascota mascota = adopcion.getMascota();
        Empleado empleado = adopcion.getEmpleado();

        StringBuilder sb = new StringBuilder();
        sb.append("=== TICKET DE ADOPCIÓN N° ").append(adopcion.getId()).append(" ===\n");
        sb.append("Emitido: ").append(fechaEmision.format(FORMATO)).append("\n");
        sb.append("Fecha de adopción: ").append(adopcion.getFecha()).append("\n\n");
        sb.append("ADOPTANTE\n");
        sb.append("  Nombre: ").append(adoptante.getNombre()).append("\n");
        sb.append("  DNI: ").append(adoptante.getDni()).append("\n");
        sb.append("  Edad: ").append(adoptante.getEdad()).append("\n");
        sb.append("  Dirección: ").append(adoptante.getDireccion()).append("\n\n");
        sb.append("MASCOTA\n");
        sb.append("  Nombre: ").append(mascota.getNombre()).append("\n");
        sb.append("  Especie: ").append(mascota.getTipo()).append("\n");
        sb.append("  Nacimiento: ").append(mascota.getFechaNacimiento()).append("\n");
        sb.append("  Peso: ").append(mascota.getPeso()).append(" kg\n");
        sb.append("  Cuidados: ").append(mascota.getRecomendacionesCuidado()).append("\n\n");
        sb.append("ATENDIDO POR\n");
        sb.append("  ").append(empleado.getNombre()).append(" (usuario: ").append(empleado.getUsuario()).append(")\n");
        if (!pasos.isEmpty()) {
            sb.append("\nPASOS REALIZADOS\n");
            for (String paso : pasos) {
                sb.append("  - ").append(paso).append("\n");
            }
        }
        return sb.toString();
    }
}
