package com.veterinaria.view;

import com.veterinaria.model.Adopcion;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

/** Pestania de historial: lista las adopciones y permite modificarlas o eliminarlas. */
public class HistorialPanel extends JPanel {
    private final AdopcionTableModel modelo = new AdopcionTableModel();
    private final JTable tabla = new JTable(modelo);
    private final JButton modificarButton = new JButton("Modificar...");
    private final JButton eliminarButton = new JButton("Eliminar");
    private final JButton actualizarButton = new JButton("Actualizar");
    private final JLabel resumenLabel = new JLabel(" ");

    public HistorialPanel() {
        super(new BorderLayout(0, 8));
        setBorder(Estilos.margen(10));

        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setAutoCreateRowSorter(true);
        tabla.setRowHeight(22);
        tabla.getColumnModel().getColumn(0).setMaxWidth(45);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel inferior = new JPanel(new BorderLayout());
        inferior.add(resumenLabel, BorderLayout.WEST);
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        botones.add(actualizarButton);
        botones.add(eliminarButton);
        botones.add(modificarButton);
        inferior.add(botones, BorderLayout.EAST);
        add(inferior, BorderLayout.SOUTH);
    }

    public void setAdopciones(List<Adopcion> adopciones) {
        modelo.setElementos(adopciones);
    }

    /** @return la adopcion seleccionada o null si no hay seleccion. */
    public Adopcion getAdopcionSeleccionada() {
        int fila = tabla.getSelectedRow();
        return fila < 0 ? null : modelo.getElemento(tabla.convertRowIndexToModel(fila));
    }

    public void setResumen(String resumen) {
        resumenLabel.setText(resumen);
    }

    public void addModificarListener(ActionListener listener) {
        modificarButton.addActionListener(listener);
        // Doble clic sobre una fila equivale a "Modificar".
        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && tabla.getSelectedRow() >= 0) {
                    modificarButton.doClick();
                }
            }
        });
    }

    public void addEliminarListener(ActionListener listener) {
        eliminarButton.addActionListener(listener);
    }

    public void addActualizarListener(ActionListener listener) {
        actualizarButton.addActionListener(listener);
    }
}
