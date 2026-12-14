package com.veterinaria.dao.impl;

import com.veterinaria.dao.AdoptanteDAO;
import com.veterinaria.dto.AdoptanteDTO;
import com.veterinaria.exception.DAOException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AdoptanteDAOImpl extends AbstractDAO implements AdoptanteDAO {

    @Override
    public Integer insertar(AdoptanteDTO dto) throws DAOException {
        return ejecutar("registrar adoptante", conn -> insertar(conn, dto));
    }

    @Override
    public Optional<AdoptanteDTO> buscarPorId(Integer id) throws DAOException {
        return ejecutar("buscar adoptante", conn -> {
            try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM adoptante WHERE id = ?")) {
                ps.setInt(1, id);
                return unico(ps);
            }
        });
    }

    @Override
    public Optional<AdoptanteDTO> buscarPorDni(String dni) throws DAOException {
        return ejecutar("buscar adoptante", conn -> buscarPorDni(conn, dni));
    }

    @Override
    public List<AdoptanteDTO> listarTodos() throws DAOException {
        return ejecutar("listar adoptantes", conn -> {
            List<AdoptanteDTO> lista = new ArrayList<>();
            try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM adoptante ORDER BY nombre");
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
            return lista;
        });
    }

    @Override
    public boolean actualizar(AdoptanteDTO dto) throws DAOException {
        return ejecutar("actualizar adoptante", conn -> actualizar(conn, dto));
    }

    @Override
    public boolean eliminar(Integer id) throws DAOException {
        return ejecutar("eliminar adoptante", conn -> eliminar(conn, id));
    }

    @Override
    public int contarAdopciones(int idAdoptante) throws DAOException {
        return ejecutar("contar adopciones del adoptante", conn -> contarAdopciones(conn, idAdoptante));
    }

    // ---- Operaciones sobre una conexion dada: AdopcionDAOImpl las usa dentro de sus transacciones ----

    int insertar(Connection conn, AdoptanteDTO dto) throws SQLException {
        String sql = "INSERT INTO adoptante (nombre, dni, edad, direccion) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, dto.getNombre());
            ps.setString(2, dto.getDni());
            ps.setInt(3, dto.getEdad());
            ps.setString(4, dto.getDireccion());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                keys.next();
                return keys.getInt(1);
            }
        }
    }

    Optional<AdoptanteDTO> buscarPorDni(Connection conn, String dni) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM adoptante WHERE dni = ?")) {
            ps.setString(1, dni);
            return unico(ps);
        }
    }

    boolean actualizar(Connection conn, AdoptanteDTO dto) throws SQLException {
        String sql = "UPDATE adoptante SET nombre = ?, edad = ?, direccion = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dto.getNombre());
            ps.setInt(2, dto.getEdad());
            ps.setString(3, dto.getDireccion());
            ps.setInt(4, dto.getId());
            return ps.executeUpdate() > 0;
        }
    }

    boolean eliminar(Connection conn, int id) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM adoptante WHERE id = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    int contarAdopciones(Connection conn, int idAdoptante) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM adopcion WHERE id_adoptante = ?")) {
            ps.setInt(1, idAdoptante);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }

    private Optional<AdoptanteDTO> unico(PreparedStatement ps) throws SQLException {
        try (ResultSet rs = ps.executeQuery()) {
            return rs.next() ? Optional.of(mapear(rs)) : Optional.empty();
        }
    }

    private AdoptanteDTO mapear(ResultSet rs) throws SQLException {
        return new AdoptanteDTO(rs.getInt("id"), rs.getString("nombre"), rs.getString("dni"),
                rs.getInt("edad"), rs.getString("direccion"));
    }
}
