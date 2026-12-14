package com.veterinaria.dao;

import com.veterinaria.dto.AdopcionDTO;

/*abm
 insertar: crea o actualiza el adoptante (por DNI), marca la mascota como adoptada y registra la adopcion
 actualizar: actualiza los datos del adoptante; si cambia la mascota, libera la anterior y reserva la nueva
eliminar: borra la adopcion, deja la mascota disponible y borra el adoptante si no le quedan adopciones
 */
public interface AdopcionDAO extends GenericDAO<AdopcionDTO, Integer> {
}
