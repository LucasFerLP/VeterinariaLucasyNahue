package com.veterinaria.view;

import com.veterinaria.model.Adopcion;

public class AdopcionTableModel extends ListaTableModel<Adopcion> {
    public AdopcionTableModel() {
        super("N°", "Fecha", "Adoptante", "DNI", "Dirección", "Mascota", "Especie", "Empleado");
    }

    @Override
    protected Object valor(Adopcion a, int columna) {
        switch (columna) {
            case 0: return a.getId();
            case 1: return a.getFecha();
            case 2: return a.getAdoptante().getNombre();
            case 3: return a.getAdoptante().getDni();
            case 4: return a.getAdoptante().getDireccion();
            case 5: return a.getMascota().getNombre();
            case 6: return a.getMascota().getTipo();
            case 7: return a.getEmpleado().getNombre();
            default: return "";
        }
    }
}
