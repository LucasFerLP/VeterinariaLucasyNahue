package com.veterinaria.view;

import com.veterinaria.model.Mascota;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.util.List;

/** Pestania de alta de adopcion: datos del adoptante + mascota disponible. */
public class NuevaAdopcionPanel extends JPanel {
    private final JTextField dniField = new JTextField(14);
    private final JTextField nombreField = new JTextField(20);
    private final JTextField edadField = new JTextField(4);
    private final JTextField direccionField = new JTextField(20);
    private final JComboBox<Mascota> mascotaCombo = new JComboBox<>();
    private final JLabel recomendacionesLabel = new JLabel(" ");
    private final JButton registrarButton = new JButton("Registrar adopción");
    private final JButton limpiarButton = new JButton("Limpiar");
    private final JTextArea ticketArea = new JTextArea(20, 42);

    public NuevaAdopcionPanel() {
        super(new BorderLayout());
        setBorder(Estilos.margen(10));

        Formulario form = new Formulario();
        Estilos.seccion(form, "Datos de la adopción");
        form.agregar("DNI:", dniField);
        form.agregar("Nombre y apellido:", nombreField);
        form.agregar("Edad:", edadField);
        form.agregar("Dirección:", direccionField);
        form.agregar("Mascota disponible:", mascotaCombo);
        form.agregar("Cuidados:", recomendacionesLabel);
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        botones.add(limpiarButton);
        botones.add(registrarButton);
        form.agregarFilaCompleta(botones);
        form.agregarFilaCompleta(new JLabel("<html><i>Si el DNI ya existe, se actualizan los datos del adoptante.</i></html>"));
        form.cerrar();

        ticketArea.setEditable(false);
        ticketArea.setFont(Estilos.MONO);
        ticketArea.setLineWrap(true);
        ticketArea.setWrapStyleWord(true);
        JScrollPane ticketScroll = new JScrollPane(ticketArea);
        Estilos.seccion(ticketScroll, "Ticket");

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, form, ticketScroll);
        split.setResizeWeight(0.5);
        split.setBorder(null);
        add(split, BorderLayout.CENTER);
    }

    public String getDni() { return dniField.getText().trim(); }
    public String getNombre() { return nombreField.getText().trim(); }
    public String getEdad() { return edadField.getText().trim(); }
    public String getDireccion() { return direccionField.getText().trim(); }

    public Mascota getMascotaSeleccionada() {
        return (Mascota) mascotaCombo.getSelectedItem();
    }

    public void setMascotasDisponibles(List<Mascota> mascotas) {
        mascotaCombo.removeAllItems();
        for (Mascota mascota : mascotas) {
            mascotaCombo.addItem(mascota);
        }
    }

    public void mostrarRecomendaciones(String texto) {
        recomendacionesLabel.setText("<html>" + (texto == null ? "" : texto) + "</html>");
    }

    public void mostrarTicket(String ticket) {
        ticketArea.setText(ticket);
        ticketArea.setCaretPosition(0);
    }

    public void limpiarFormulario() {
        dniField.setText("");
        nombreField.setText("");
        edadField.setText("");
        direccionField.setText("");
        dniField.requestFocusInWindow();
    }

    public void addRegistrarListener(ActionListener listener) {
        registrarButton.addActionListener(listener);
    }

    public void addLimpiarListener(ActionListener listener) {
        limpiarButton.addActionListener(listener);
    }

    public void addMascotaSeleccionadaListener(ActionListener listener) {
        mascotaCombo.addActionListener(listener);
    }
}
