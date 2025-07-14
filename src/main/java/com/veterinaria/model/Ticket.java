package com.veterinaria.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ticket {
    private final RegistroAdopcion adopcion;
    private final LocalDateTime fechaEmision;

    public Ticket(RegistroAdopcion adopcion) {
        this.adopcion = adopcion;
        this.fechaEmision = LocalDateTime.now();
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        StringBuilder ticket = new StringBuilder();
        ticket.append("=== TICKET DE ADOPCIÓN ===\n");
        ticket.append("Fecha: ").append(fechaEmision.format(formatter)).append("\n\n");
        ticket.append("Datos del Adoptante:\n");
        ticket.append("Nombre: ").append(adopcion.getAdoptante().getNombre()).append("\n");
        ticket.append("ID: ").append(adopcion.getAdoptante().getNombre()).append("\n");
        ticket.append("Edad: ").append(adopcion.getAdoptante().getEdad()).append("\n");
        ticket.append("Dirección: ").append(adopcion.getAdoptante().getDireccion()).append("\n\n");
        ticket.append("Datos de la Mascota:\n");
        ticket.append("Nombre: ").append(adopcion.getMascota().getNombre()).append("\n");
        ticket.append("Tipo: ").append(adopcion.getMascota().getTipo()).append("\n");
        ticket.append("Fecha de Nacimiento: ").append(adopcion.getMascota().getFechaNacimiento()).append("\n");
        ticket.append("Peso: ").append(adopcion.getMascota().getPeso()).append(" kg\n\n");
        ticket.append("Empleado que procesó la adopción:\n");
        ticket.append("Nombre: ").append(adopcion.getEmpleado().getNombre()).append("\n");
        ticket.append("ID: ").append(adopcion.getEmpleado().getUsuario()).append("\n");
        return ticket.toString();
    }
} 