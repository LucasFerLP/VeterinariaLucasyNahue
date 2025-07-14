package com.veterinaria.dao;

import com.veterinaria.database.DatabaseManager;
import com.veterinaria.model.Perro;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class MascotaDAO {
    public boolean registrarMascota(Perro perro) {
        String sql = "INSERT INTO mascota (nombre, especie, fecha_nacimiento, peso) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, perro.getNombre());
            stmt.setString(2, perro.getTipo());
            stmt.setDate(3, java.sql.Date.valueOf(perro.getFechaNacimiento()));
            stmt.setDouble(4, perro.getPeso());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Perro buscarPorNombreYEspecie(String nombre, String especie) {
        String sql = "SELECT * FROM mascota WHERE nombre = ? AND especie = ?";
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nombre);
            stmt.setString(2, especie);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Perro perro = new Perro(
                        rs.getString("nombre"),
                        rs.getDate("fecha_nacimiento").toLocalDate(),
                        rs.getDouble("peso")
                );
                perro.setId(rs.getInt("id"));
                return perro;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
} 