package com.veterinaria.dao;

import com.veterinaria.database.DatabaseManager;
import com.veterinaria.model.Empleado;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmpleadoDAO {
    public boolean registrarEmpleado(Empleado empleado) {
        String sql = "INSERT INTO empleado (nombre, usuario, password) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, empleado.getNombre());
            stmt.setString(2, empleado.getUsuario());
            stmt.setString(3, empleado.getPassword());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Empleado buscarPorUsuarioYPassword(String usuario, String password) {
        String sql = "SELECT * FROM empleado WHERE usuario = ? AND password = ?";
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, usuario);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Empleado empleado = new Empleado(
                        rs.getString("nombre"),
                        rs.getString("usuario"),
                        rs.getString("password")
                );
                empleado.setId(rs.getInt("id"));
                return empleado;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
} 