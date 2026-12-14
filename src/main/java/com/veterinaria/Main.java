package com.veterinaria;

import com.veterinaria.controller.Navegador;
import com.veterinaria.database.DatabaseManager;
import com.veterinaria.service.AdopcionService;
import com.veterinaria.service.EmpleadoService;
import com.veterinaria.service.MascotaService;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            aplicarLookAndFeel();
            try {
                DatabaseManager.getInstance(); 
            } catch (IllegalStateException e) {
                JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
            Navegador navegador = new Navegador(new EmpleadoService(), new AdopcionService(), new MascotaService());
            navegador.mostrarLogin();
        });
    }

    private static void aplicarLookAndFeel() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    return;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException e) {
            // Si Nimbus no esta disponible se usa el look and feel por defecto.
        }
    }
}
