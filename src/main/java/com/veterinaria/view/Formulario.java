package com.veterinaria.view;

import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

/** Panel de formulario de dos columnas (etiqueta / campo) con GridBagLayout. */
class Formulario extends JPanel {
    private int fila;

    Formulario() {
        super(new GridBagLayout());
    }

    void agregar(String etiqueta, JComponent campo) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = fila;
        c.insets = new Insets(4, 4, 4, 8);
        c.anchor = GridBagConstraints.LINE_START;
        add(new JLabel(etiqueta), c);

        c.gridx = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        add(campo, c);
        fila++;
    }

    void agregarFilaCompleta(JComponent componente) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = fila;
        c.gridwidth = 2;
        c.insets = new Insets(10, 4, 4, 4);
        c.anchor = GridBagConstraints.LINE_END;
        add(componente, c);
        fila++;
    }

    void agregarTitulo(String texto) {
        javax.swing.JLabel titulo = new javax.swing.JLabel(texto);
        titulo.setFont(Estilos.SUBTITULO);
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = fila;
        c.gridwidth = 2;
        c.insets = new Insets(fila == 0 ? 0 : 12, 4, 4, 4);
        c.anchor = GridBagConstraints.LINE_START;
        add(titulo, c);
        fila++;
    }

    /** Empuja el contenido hacia arriba ocupando el espacio sobrante. */
    void cerrar() {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = fila;
        c.weighty = 1;
        add(new JPanel(), c);
    }
}
