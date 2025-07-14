package com.veterinaria.dao;

import com.veterinaria.database.DatabaseManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AdopcionDAO {
    public boolean registrarAdopcion(int idEmpleado, int idAdoptante, int idMascota, LocalDate fecha) {
        String sql = "INSERT INTO adopcion (id_empleado, id_adoptante, id_mascota, fecha) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEmpleado);
            stmt.setInt(2, idAdoptante);
            stmt.setInt(3, idMascota);
            stmt.setDate(4, java.sql.Date.valueOf(fecha));
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<String> obtenerAdopciones() {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT * FROM adopcion";
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String resumen = "Empleado: " + rs.getInt("id_empleado") +
                        ", Adoptante: " + rs.getInt("id_adoptante") +
                        ", Mascota: " + rs.getInt("id_mascota") +
                        ", Fecha: " + rs.getDate("fecha");
                lista.add(resumen);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
} 