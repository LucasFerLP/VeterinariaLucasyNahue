package com.veterinaria.view;

import com.veterinaria.model.Especie;
import com.veterinaria.model.Mascota;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.util.List;

/** Pestania de mascotas: alta de mascotas para adopcion y listado con su estado. */
public class MascotasPanel extends JPanel {
    private final JTextField nombreField = new JTextField(14);
    private final JComboBox<Especie> especieCombo = new JComboBox<>(Especie.values());
    private final JTextField fechaNacField = new JTextField(10);
    private final JTextField pesoField = new JTextField(6);
    private final JButton registrarButton = new JButton("Registrar mascota");
    private final MascotaTableModel modelo = new MascotaTableModel();
    private final JTable tabla = new JTable(modelo);
    private final JButton eliminarButton = new JButton("Eliminar mascota");

    public MascotasPanel() {
        super(new BorderLayout(0, 8));
        setBorder(Estilos.margen(10));

        Formulario form = new Formulario();
        Estilos.seccion(form, "Nueva mascota");
        form.agregar("Nombre:", nombreField);
        form.agregar("Especie:", especieCombo);
        form.agregar("Nacimiento (AAAA-MM-DD):", fechaNacField);
        form.agregar("Peso (kg):", pesoField);
        form.agregarFilaCompleta(registrarButton);
        form.cerrar();

        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setAutoCreateRowSorter(true);
        tabla.setRowHeight(22);
        tabla.getColumnModel().getColumn(0).setMaxWidth(45);
        JPanel listado = new JPanel(new BorderLayout(0, 6));
        Estilos.seccion(listado, "Mascotas de la veterinaria");
        listado.add(new JScrollPane(tabla), BorderLayout.CENTER);
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        botones.add(eliminarButton);
        listado.add(botones, BorderLayout.SOUTH);

        add(form, BorderLayout.WEST);
        add(listado, BorderLayout.CENTER);
    }

    public String getNombre() { return nombreField.getText().trim(); }
    public Especie getEspecie() { return (Especie) especieCombo.getSelectedItem(); }
    public String getFechaNacimiento() { return fechaNacField.getText().trim(); }
    public String getPeso() { return pesoField.getText().trim().replace(',', '.'); }

    public void limpiarFormulario() {
        nombreField.setText("");
        fechaNacField.setText("");
        pesoField.setText("");
        nombreField.requestFocusInWindow();
    }

    public void setMascotas(List<Mascota> mascotas) {
        modelo.setElementos(mascotas);
    }

    public Mascota getMascotaSeleccionada() {
        int fila = tabla.getSelectedRow();
        return fila < 0 ? null : modelo.getElemento(tabla.convertRowIndexToModel(fila));
    }

    public void addRegistrarListener(ActionListener listener) {
        registrarButton.addActionListener(listener);
    }

    public void addEliminarListener(ActionListener listener) {
        eliminarButton.addActionListener(listener);
    }
}
