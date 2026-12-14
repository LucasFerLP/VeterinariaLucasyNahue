package com.veterinaria.proceso;

import com.veterinaria.model.Adopcion;

import java.util.List;

public class ProcesoAdopcionConejo extends ProcesoAdopcion {
    public ProcesoAdopcionConejo(Adopcion adopcion) {
        super(adopcion);
    }

    @Override
    protected List<String> pasosEspecificos() {
        return List.of("Recomendar cuidados de jaula", "Verificar alimentación especial");
    }
}
