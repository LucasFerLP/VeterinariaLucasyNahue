package com.veterinaria.view;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;

public class LoginView extends JFrame {
    private final JTextField usuarioField = new JTextField(16);
    private final JPasswordField passwordField = new JPasswordField(16);
    private final JButton loginButton = new JButton("Ingresar");
    private final JButton registrarButton = new JButton("Registrarse");

    public LoginView() {
        setTitle("Patitas Felices - Ingreso de empleados");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel contenido = new JPanel(new BorderLayout(0, 12));
        contenido.setBorder(Estilos.margen(20));

        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.add(Estilos.titulo("Patitas Felices"), BorderLayout.NORTH);
        encabezado.add(new JLabel("Sistema de gestión de adopciones"), BorderLayout.SOUTH);
        contenido.add(encabezado, BorderLayout.NORTH);

        Formulario form = new Formulario();
        form.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        form.agregar("Usuario:", usuarioField);
        form.agregar("Contraseña:", passwordField);
        contenido.add(form, BorderLayout.CENTER);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        botones.add(registrarButton);
        botones.add(loginButton);
        contenido.add(botones, BorderLayout.SOUTH);

        setContentPane(contenido);
        getRootPane().setDefaultButton(loginButton);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    public String getUsuario() {
        return usuarioField.getText().trim();
    }

    public String getPassword() {
        return new String(passwordField.getPassword());
    }

    public void limpiarPassword() {
        passwordField.setText("");
    }

    public void addLoginListener(ActionListener listener) {
        loginButton.addActionListener(listener);
    }

    public void addRegistrarListener(ActionListener listener) {
        registrarButton.addActionListener(listener);
    }

    /** Pide el nombre completo para registrar un empleado nuevo. Devuelve null si se cancela. */
    public String pedirNombreCompleto() {
        return JOptionPane.showInputDialog(this, "Ingrese su nombre completo:", "Registro de empleado",
                JOptionPane.QUESTION_MESSAGE);
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Patitas Felices", JOptionPane.INFORMATION_MESSAGE);
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
