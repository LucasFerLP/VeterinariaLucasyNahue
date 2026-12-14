package com.veterinaria.view;

import com.veterinaria.model.Mascota;

public class MascotaTableModel extends ListaTableModel<Mascota> {
    public MascotaTableModel() {
        super("N°", "Nombre", "Especie", "Nacimiento", "Peso (kg)", "Estado");
    }

    @Override
    protected Object valor(Mascota m, int columna) {
        switch (columna) {
            case 0: return m.getId();
            case 1: return m.getNombre();
            case 2: return m.getTipo();
            case 3: return m.getFechaNacimiento();
            case 4: return m.getPeso();
            case 5: return m.isDisponible() ? "Disponible" : "Adoptada";
            default: return "";
        }
    }
}
