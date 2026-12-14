package com.veterinaria.proceso;

import com.veterinaria.model.Adopcion;

import java.util.List;

public class ProcesoAdopcionPerro extends ProcesoAdopcion {
    public ProcesoAdopcionPerro(Adopcion adopcion) {
        super(adopcion);
    }

    @Override
    protected List<String> pasosEspecificos() {
        return List.of("Verificar vacunas obligatorias del perro", "Entregar correa y chapita identificatoria");
    }
}
