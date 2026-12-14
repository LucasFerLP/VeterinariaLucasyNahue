package com.veterinaria.view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import javax.swing.event.ChangeListener;

/** Ventana principal: encabezado con la sesion y pestanias de cada funcionalidad. */
public class PrincipalView extends JFrame {
    private final JLabel sesionLabel = new JLabel();
    private final JButton cerrarSesionButton = new JButton("Cerrar sesión");
    private final JTabbedPane pestanias = new JTabbedPane();
    private final NuevaAdopcionPanel nuevaAdopcionPanel = new NuevaAdopcionPanel();
    private final HistorialPanel historialPanel = new HistorialPanel();
    private final MascotasPanel mascotasPanel = new MascotasPanel();

    public PrincipalView() {
        setTitle("Patitas Felices - Gestión de adopciones");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel encabezado = new JPanel(new BorderLayout(12, 0));
        encabezado.setBackground(Estilos.FONDO_ENCABEZADO);
        encabezado.setBorder(Estilos.margen(10));
        encabezado.add(Estilos.titulo("Patitas Felices"), BorderLayout.WEST);
        JPanel derecha = new JPanel(new BorderLayout(10, 0));
        derecha.setOpaque(false);
        derecha.add(sesionLabel, BorderLayout.CENTER);
        derecha.add(cerrarSesionButton, BorderLayout.EAST);
        encabezado.add(derecha, BorderLayout.EAST);

        pestanias.addTab("Nueva adopción", nuevaAdopcionPanel);
        pestanias.addTab("Historial de adopciones", historialPanel);
        pestanias.addTab("Mascotas", mascotasPanel);

        getContentPane().add(encabezado, BorderLayout.NORTH);
        getContentPane().add(pestanias, BorderLayout.CENTER);
        setMinimumSize(new Dimension(900, 560));
        setSize(1000, 620);
        setLocationRelativeTo(null);
    }

    public void setEmpleado(String nombre, String usuario) {
        sesionLabel.setText("Sesión: " + nombre + " (" + usuario + ")");
    }

    public NuevaAdopcionPanel getNuevaAdopcionPanel() { return nuevaAdopcionPanel; }
    public HistorialPanel getHistorialPanel() { return historialPanel; }
    public MascotasPanel getMascotasPanel() { return mascotasPanel; }

    public void seleccionarPestania(int indice) {
        pestanias.setSelectedIndex(indice);
    }

    public void addCerrarSesionListener(ActionListener listener) {
        cerrarSesionButton.addActionListener(listener);
    }

    public void addCambioPestaniaListener(ChangeListener listener) {
        pestanias.addChangeListener(listener);
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Patitas Felices", JOptionPane.INFORMATION_MESSAGE);
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "No se pudo completar la operación", JOptionPane.ERROR_MESSAGE);
    }

    public boolean confirmar(String mensaje) {
        return JOptionPane.showConfirmDialog(this, mensaje, "Confirmar", JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE) == JOptionPane.YES_OPTION;
    }
}
