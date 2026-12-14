package com.veterinaria.dao.impl;

import com.veterinaria.dao.MascotaDAO;
import com.veterinaria.dto.MascotaDTO;
import com.veterinaria.exception.DAOException;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MascotaDAOImpl extends AbstractDAO implements MascotaDAO {

    @Override
    public Integer insertar(MascotaDTO dto) throws DAOException {
        String sql = "INSERT INTO mascota (nombre, especie, fecha_nacimiento, peso, disponible) VALUES (?, ?, ?, ?, ?)";
        return ejecutar("registrar mascota", conn -> {
            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, dto.getNombre());
                ps.setString(2, dto.getEspecie());
                ps.setDate(3, Date.valueOf(dto.getFechaNacimiento()));
                ps.setDouble(4, dto.getPeso());
                ps.setBoolean(5, dto.isDisponible());
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    keys.next();
                    return keys.getInt(1);
                }
            }
        });
    }

    @Override
    public Optional<MascotaDTO> buscarPorId(Integer id) throws DAOException {
        return ejecutar("buscar mascota", conn -> {
            try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM mascota WHERE id = ?")) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? Optional.of(mapear(rs)) : Optional.empty();
                }
            }
        });
    }

    @Override
    public List<MascotaDTO> listarTodos() throws DAOException {
        return listar("SELECT * FROM mascota ORDER BY nombre");
    }

    @Override
    public List<MascotaDTO> listarDisponibles() throws DAOException {
        return listar("SELECT * FROM mascota WHERE disponible = TRUE ORDER BY nombre");
    }

    @Override
    public boolean actualizar(MascotaDTO dto) throws DAOException {
        String sql = "UPDATE mascota SET nombre = ?, especie = ?, fecha_nacimiento = ?, peso = ? WHERE id = ?";
        return ejecutar("actualizar mascota", conn -> {
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, dto.getNombre());
                ps.setString(2, dto.getEspecie());
                ps.setDate(3, Date.valueOf(dto.getFechaNacimiento()));
                ps.setDouble(4, dto.getPeso());
                ps.setInt(5, dto.getId());
                return ps.executeUpdate() > 0;
            }
        });
    }

    /** Solo borra mascotas disponibles: una mascota adoptada esta referenciada por una adopcion. */
    @Override
    public boolean eliminar(Integer id) throws DAOException {
        return ejecutar("eliminar mascota", conn -> {
            try (PreparedStatement ps = conn.prepareStatement(
                    "DELETE FROM mascota WHERE id = ? AND disponible = TRUE")) {
                ps.setInt(1, id);
                return ps.executeUpdate() > 0;
            }
        });
    }

    // ---- Operaciones sobre una conexion dada: AdopcionDAOImpl las usa dentro de sus transacciones ----

    /**
     * Marca la mascota como adoptada solo si estaba disponible (operacion atomica).
     * @return false si la mascota no existe o ya estaba adoptada.
     */
    boolean reservar(Connection conn, int idMascota) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "UPDATE mascota SET disponible = FALSE WHERE id = ? AND disponible = TRUE")) {
            ps.setInt(1, idMascota);
            return ps.executeUpdate() > 0;
        }
    }

    /** Vuelve a dejar la mascota disponible para otra adopcion. */
    void liberar(Connection conn, int idMascota) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("UPDATE mascota SET disponible = TRUE WHERE id = ?")) {
            ps.setInt(1, idMascota);
            ps.executeUpdate();
        }
    }

    private List<MascotaDTO> listar(String sql) throws DAOException {
        return ejecutar("listar mascotas", conn -> {
            List<MascotaDTO> lista = new ArrayList<>();
            try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
            return lista;
        });
    }

    private MascotaDTO mapear(ResultSet rs) throws SQLException {
        return new MascotaDTO(rs.getInt("id"), rs.getString("nombre"), rs.getString("especie"),
                rs.getDate("fecha_nacimiento").toLocalDate(), rs.getDouble("peso"), rs.getBoolean("disponible"));
    }
}
