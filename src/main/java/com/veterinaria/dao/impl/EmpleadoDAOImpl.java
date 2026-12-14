package com.veterinaria.dao.impl;

import com.veterinaria.dao.EmpleadoDAO;
import com.veterinaria.dto.EmpleadoDTO;
import com.veterinaria.exception.DAOException;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmpleadoDAOImpl extends AbstractDAO implements EmpleadoDAO {

    @Override
    public Integer insertar(EmpleadoDTO dto) throws DAOException {
        String sql = "INSERT INTO empleado (nombre, usuario, password) VALUES (?, ?, ?)";
        return ejecutar("registrar empleado", conn -> {
            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, dto.getNombre());
                ps.setString(2, dto.getUsuario());
                ps.setString(3, dto.getPassword());
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    keys.next();
                    return keys.getInt(1);
                }
            }
        });
    }

    @Override
    public Optional<EmpleadoDTO> buscarPorId(Integer id) throws DAOException {
        return ejecutar("buscar empleado", conn -> {
            try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM empleado WHERE id = ?")) {
                ps.setInt(1, id);
                return unico(ps);
            }
        });
    }

    @Override
    public Optional<EmpleadoDTO> buscarPorUsuario(String usuario) throws DAOException {
        return ejecutar("buscar empleado", conn -> {
            try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM empleado WHERE usuario = ?")) {
                ps.setString(1, usuario);
                return unico(ps);
            }
        });
    }

    @Override
    public List<EmpleadoDTO> listarTodos() throws DAOException {
        return ejecutar("listar empleados", conn -> {
            List<EmpleadoDTO> lista = new ArrayList<>();
            try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM empleado ORDER BY nombre");
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
            return lista;
        });
    }

    @Override
    public boolean actualizar(EmpleadoDTO dto) throws DAOException {
        String sql = "UPDATE empleado SET nombre = ?, usuario = ?, password = ? WHERE id = ?";
        return ejecutar("actualizar empleado", conn -> {
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, dto.getNombre());
                ps.setString(2, dto.getUsuario());
                ps.setString(3, dto.getPassword());
                ps.setInt(4, dto.getId());
                return ps.executeUpdate() > 0;
            }
        });
    }

    @Override
    public boolean eliminar(Integer id) throws DAOException {
        return ejecutar("eliminar empleado", conn -> {
            try (PreparedStatement ps = conn.prepareStatement("DELETE FROM empleado WHERE id = ?")) {
                ps.setInt(1, id);
                return ps.executeUpdate() > 0;
            }
        });
    }

    private Optional<EmpleadoDTO> unico(PreparedStatement ps) throws SQLException {
        try (ResultSet rs = ps.executeQuery()) {
            return rs.next() ? Optional.of(mapear(rs)) : Optional.empty();
        }
    }

    private EmpleadoDTO mapear(ResultSet rs) throws SQLException {
        return new EmpleadoDTO(rs.getInt("id"), rs.getString("nombre"),
                rs.getString("usuario"), rs.getString("password"));
    }
}
