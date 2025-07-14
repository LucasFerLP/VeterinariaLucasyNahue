package com.veterinaria;

import com.veterinaria.dao.EmpleadoDAO;
import com.veterinaria.view.LoginView;
import com.veterinaria.controller.LoginController;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            LoginView view = new LoginView();
            EmpleadoDAO empleadoDAO = new EmpleadoDAO();
            new LoginController(view, empleadoDAO);
            view.setVisible(true);
        });
    }
} 