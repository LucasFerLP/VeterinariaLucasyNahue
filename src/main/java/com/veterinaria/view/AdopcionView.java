package com.veterinaria.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class AdopcionView extends JFrame {
    private JTextField nombreAdoptanteField, dniAdoptanteField, edadAdoptanteField, direccionAdoptanteField;
    private JTextField nombreMascotaField, especieMascotaField, fechaNacMascotaField, pesoMascotaField;
    private JButton registrarButton;
    private JButton cerrarSesionButton;
    private JTextArea recomendacionesArea, ticketArea;
    private JScrollPane ticketScrollPane;

    public AdopcionView() {
        setTitle("Registrar Adopción");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 500);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(11, 2, 5, 5));

        add(new JLabel("Nombre Adoptante:"));
        nombreAdoptanteField = new JTextField();
        add(nombreAdoptanteField);

        add(new JLabel("DNI Adoptante:"));
        dniAdoptanteField = new JTextField();
        add(dniAdoptanteField);

        add(new JLabel("Edad Adoptante:"));
        edadAdoptanteField = new JTextField();
        add(edadAdoptanteField);

        add(new JLabel("Dirección Adoptante:"));
        direccionAdoptanteField = new JTextField();
        add(direccionAdoptanteField);

        add(new JLabel("Nombre Mascota:"));
        nombreMascotaField = new JTextField();
        add(nombreMascotaField);

        add(new JLabel("Especie Mascota:"));
        especieMascotaField = new JTextField();
        add(especieMascotaField);

        add(new JLabel("Fecha Nac. Mascota (YYYY-MM-DD):"));
        fechaNacMascotaField = new JTextField();
        add(fechaNacMascotaField);

        add(new JLabel("Peso Mascota (kg):"));
        pesoMascotaField = new JTextField();
        add(pesoMascotaField);

        registrarButton = new JButton("Registrar Adopción");
        add(registrarButton);

        cerrarSesionButton = new JButton("Cerrar Sesión");
        add(cerrarSesionButton);

        recomendacionesArea = new JTextArea(2, 20);
        recomendacionesArea.setEditable(false);
        add(recomendacionesArea);

        ticketArea = new JTextArea(4, 20);
        ticketArea.setEditable(false);
        ticketScrollPane = new JScrollPane(ticketArea);
        add(ticketScrollPane);
    }

    public String getNombreAdoptante() { return nombreAdoptanteField.getText(); }
    public String getDniAdoptante() { return dniAdoptanteField.getText(); }
    public int getEdadAdoptante() { return Integer.parseInt(edadAdoptanteField.getText()); }
    public String getDireccionAdoptante() { return direccionAdoptanteField.getText(); }
    public String getNombreMascota() { return nombreMascotaField.getText(); }
    public String getEspecieMascota() { return especieMascotaField.getText(); }
    public String getFechaNacMascota() { return fechaNacMascotaField.getText(); }
    public double getPesoMascota() { return Double.parseDouble(pesoMascotaField.getText()); }

    public void addRegistrarListener(ActionListener listener) {
        registrarButton.addActionListener(listener);
    }

    public void addCerrarSesionListener(ActionListener listener) {
        cerrarSesionButton.addActionListener(listener);
    }

    public void mostrarRecomendaciones(String recomendaciones) {
        recomendacionesArea.setText(recomendaciones);
    }

    public void mostrarTicket(String ticket) {
        ticketArea.setText(ticket);
        JOptionPane.showMessageDialog(this, "¡Adopción realizada con éxito!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
} 