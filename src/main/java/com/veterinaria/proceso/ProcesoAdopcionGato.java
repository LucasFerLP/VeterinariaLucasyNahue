package com.veterinaria.proceso;

import com.veterinaria.model.Adopcion;

import java.util.List;

public class ProcesoAdopcionGato extends ProcesoAdopcion {
    public ProcesoAdopcionGato(Adopcion adopcion) {
        super(adopcion);
    }

    @Override
    protected List<String> pasosEspecificos() {
        return List.of("Comprobar si es necesario entregar arenero", "Verificar vacunas y desparasitación");
    }
}
