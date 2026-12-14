package com.veterinaria.view;

import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.border.Border;
import java.awt.Color;
import java.awt.Font;

/** Constantes visuales compartidas por todas las pantallas. */
final class Estilos {
    static final Color PRIMARIO = new Color(0x2E7D6B);
    static final Color FONDO_ENCABEZADO = new Color(0xE8F3EF);
    static final Font TITULO = new Font("SansSerif", Font.BOLD, 20);
    static final Font SUBTITULO = new Font("SansSerif", Font.BOLD, 14);
    static final Font MONO = new Font(Font.MONOSPACED, Font.PLAIN, 12);

    private Estilos() {
    }

    static Border margen(int px) {
        return BorderFactory.createEmptyBorder(px, px, px, px);
    }

    static JLabel titulo(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(TITULO);
        label.setForeground(PRIMARIO);
        return label;
    }

    static void seccion(JComponent componente, String titulo) {
        componente.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(titulo), margen(6)));
    }
}
