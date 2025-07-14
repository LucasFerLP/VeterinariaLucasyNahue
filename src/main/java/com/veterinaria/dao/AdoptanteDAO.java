package com.veterinaria.dao;

import com.veterinaria.database.DatabaseManager;
import com.veterinaria.model.Adoptante;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdoptanteDAO {
    public boolean registrarAdoptante(Adoptante adoptante) {
        String sql = "INSERT INTO adoptante (nombre, dni, edad, direccion) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, adoptante.getNombre());
            stmt.setString(2, adoptante.getDni());
            stmt.setInt(3, adoptante.getEdad());
            stmt.setString(4, adoptante.getDireccion());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Adoptante buscarPorNombreYDireccion(String nombre, String direccion) {
        String sql = "SELECT * FROM adoptante WHERE nombre = ? AND direccion = ?";
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nombre);
            stmt.setString(2, direccion);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Adoptante adoptante = new Adoptante(
                        rs.getString("nombre"),
                        rs.getString("dni"),
                        rs.getInt("edad"),
                        rs.getString("direccion")
                );
                adoptante.setId(rs.getInt("id"));
                return adoptante;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
} 