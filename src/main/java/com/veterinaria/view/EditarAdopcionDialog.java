package com.veterinaria.view;

import com.veterinaria.model.Adopcion;
import com.veterinaria.model.Mascota;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;

/**
 * Dialogo modal para modificar una adopcion. Solo muestra y devuelve datos;
 * la validacion y el guardado los hace el controlador a traves del servicio.
 */
public class EditarAdopcionDialog extends JDialog {
    private final JTextField dniField = new JTextField(14);
    private final JTextField nombreField = new JTextField(20);
    private final JTextField edadField = new JTextField(4);
    private final JTextField direccionField = new JTextField(20);
    private final JComboBox<Mascota> mascotaCombo = new JComboBox<>();
    private final JTextField fechaField = new JTextField(10);
    private boolean confirmado;

    /**
     * @param opcionesMascota la mascota actual seguida de las mascotas disponibles.
     */
    public EditarAdopcionDialog(JFrame owner, Adopcion adopcion, List<Mascota> opcionesMascota) {
        super(owner, "Modificar adopción N° " + adopcion.getId(), true);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        dniField.setText(adopcion.getAdoptante().getDni());
        dniField.setEditable(false);
        nombreField.setText(adopcion.getAdoptante().getNombre());
        edadField.setText(String.valueOf(adopcion.getAdoptante().getEdad()));
        direccionField.setText(adopcion.getAdoptante().getDireccion());
        for (Mascota mascota : opcionesMascota) {
            mascotaCombo.addItem(mascota);
        }
        mascotaCombo.setSelectedItem(adopcion.getMascota());
        fechaField.setText(adopcion.getFecha().toString());

        Formulario form = new Formulario();
        form.setBorder(Estilos.margen(12));
        form.agregarTitulo("Adoptante");
        form.agregar("DNI (no editable):", dniField);
        form.agregar("Nombre y apellido:", nombreField);
        form.agregar("Edad:", edadField);
        form.agregar("Dirección:", direccionField);
        form.agregarTitulo("Adopción");
        form.agregar("Mascota:", mascotaCombo);
        form.agregar("Fecha (AAAA-MM-DD):", fechaField);

        JButton guardar = new JButton("Guardar cambios");
        JButton cancelar = new JButton("Cancelar");
        guardar.addActionListener(e -> {
            confirmado = true;
            setVisible(false);
        });
        cancelar.addActionListener(e -> setVisible(false));
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        botones.add(cancelar);
        botones.add(guardar);

        getContentPane().add(form, BorderLayout.CENTER);
        getContentPane().add(botones, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(guardar);
        pack();
        setLocationRelativeTo(owner);
    }

    /** Muestra el dialogo (bloquea hasta que se cierra) y devuelve si se confirmaron los cambios. */
    public boolean mostrar() {
        confirmado = false;
        setVisible(true);
        return confirmado;
    }

    public String getNombre() { return nombreField.getText().trim(); }
    public String getEdad() { return edadField.getText().trim(); }
    public String getDireccion() { return direccionField.getText().trim(); }
    public Mascota getMascota() { return (Mascota) mascotaCombo.getSelectedItem(); }
    public String getFecha() { return fechaField.getText().trim(); }
}
