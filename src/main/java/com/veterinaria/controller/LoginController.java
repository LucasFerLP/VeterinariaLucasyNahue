package com.veterinaria.controller;

import com.veterinaria.dao.EmpleadoDAO;
import com.veterinaria.model.Empleado;
import com.veterinaria.view.LoginView;
import com.veterinaria.view.AdopcionView;
import com.veterinaria.controller.AdopcionController;
import com.veterinaria.dao.AdoptanteDAO;
import com.veterinaria.dao.MascotaDAO;
import com.veterinaria.dao.AdopcionDAO;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class LoginController {
    private LoginView view;
    private EmpleadoDAO empleadoDAO;

    public LoginController(LoginView view, EmpleadoDAO empleadoDAO) {
        this.view = view;
        this.empleadoDAO = empleadoDAO;
        this.view.addLoginListener(new LoginListener());
        this.view.addRegisterListener(new RegisterListener());
    }

    class LoginListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String usuario = view.getUsuario();
            String password = view.getPassword();
            Empleado empleado = empleadoDAO.buscarPorUsuarioYPassword(usuario, password);
            if (empleado != null) {
                view.mostrarMensaje("Login exitoso. ¡Bienvenido, " + empleado.getNombre() + "!");
                view.setVisible(false);
                AdopcionView adopcionView = new AdopcionView();
                new AdopcionController(adopcionView, new AdoptanteDAO(), new MascotaDAO(), new AdopcionDAO(), empleado);
                adopcionView.setVisible(true);
            } else {
                view.mostrarMensaje("Usuario o contraseña incorrectos.");
            }
        }
    }

    class RegisterListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String usuario = view.getUsuario();
            String password = view.getPassword();
            String nombre = JOptionPane.showInputDialog(view, "Ingrese su nombre completo:");
            if (nombre != null && !nombre.isEmpty()) {
                Empleado nuevo = new Empleado(nombre, usuario, password);
                boolean registrado = empleadoDAO.registrarEmpleado(nuevo);
                if (registrado) {
                    view.mostrarMensaje("Empleado registrado correctamente.");
                } else {
                    view.mostrarMensaje("No se pudo registrar el empleado. ¿Usuario ya existe?");
                }
            } else {
                view.mostrarMensaje("Debe ingresar un nombre válido.");
            }
        }
    }
} 