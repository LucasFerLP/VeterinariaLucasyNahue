package com.veterinaria.dao.impl;

import com.veterinaria.dao.AdopcionDAO;
import com.veterinaria.dto.AdopcionDTO;
import com.veterinaria.dto.AdoptanteDTO;
import com.veterinaria.dto.EmpleadoDTO;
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

public class AdopcionDAOImpl extends AbstractDAO implements AdopcionDAO {
    private static final String SELECT_COMPLETO =
            "SELECT a.id, a.fecha,"
            + " e.id AS e_id, e.nombre AS e_nombre, e.usuario AS e_usuario,"
            + " ad.id AS ad_id, ad.nombre AS ad_nombre, ad.dni AS ad_dni, ad.edad AS ad_edad, ad.direccion AS ad_direccion,"
            + " m.id AS m_id, m.nombre AS m_nombre, m.especie AS m_especie, m.fecha_nacimiento AS m_fecha_nac,"
            + " m.peso AS m_peso, m.disponible AS m_disponible"
            + " FROM adopcion a"
            + " JOIN empleado e ON e.id = a.id_empleado"
            + " JOIN adoptante ad ON ad.id = a.id_adoptante"
            + " JOIN mascota m ON m.id = a.id_mascota";

    private final AdoptanteDAOImpl adoptanteDAO;
    private final MascotaDAOImpl mascotaDAO;

    public AdopcionDAOImpl() {
        this(new AdoptanteDAOImpl(), new MascotaDAOImpl());
    }

    public AdopcionDAOImpl(AdoptanteDAOImpl adoptanteDAO, MascotaDAOImpl mascotaDAO) {
        this.adoptanteDAO = adoptanteDAO;
        this.mascotaDAO = mascotaDAO;
    }

    @Override
    public Integer insertar(AdopcionDTO dto) throws DAOException {
        return ejecutarEnTransaccion("registrar adopción", conn -> {
            int idAdoptante = guardarAdoptante(conn, dto.getAdoptante());

            if (!mascotaDAO.reservar(conn, dto.getMascota().getId())) {
                throw new SQLException("La mascota seleccionada ya no está disponible");
            }

            String sql = "INSERT INTO adopcion (id_empleado, id_adoptante, id_mascota, fecha) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, dto.getEmpleado().getId());
                ps.setInt(2, idAdoptante);
                ps.setInt(3, dto.getMascota().getId());
                ps.setDate(4, Date.valueOf(dto.getFecha()));
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    keys.next();
                    return keys.getInt(1);
                }
            }
        });
    }

    @Override
    public Optional<AdopcionDTO> buscarPorId(Integer id) throws DAOException {
        return ejecutar("buscar adopción", conn -> {
            try (PreparedStatement ps = conn.prepareStatement(SELECT_COMPLETO + " WHERE a.id = ?")) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? Optional.of(mapear(rs)) : Optional.empty();
                }
            }
        });
    }

    @Override
    public List<AdopcionDTO> listarTodos() throws DAOException {
        return ejecutar("listar adopciones", conn -> {
            List<AdopcionDTO> lista = new ArrayList<>();
            try (PreparedStatement ps = conn.prepareStatement(SELECT_COMPLETO + " ORDER BY a.fecha DESC, a.id DESC");
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
            return lista;
        });
    }

    @Override
    public boolean actualizar(AdopcionDTO dto) throws DAOException {
        return ejecutarEnTransaccion("modificar adopción", conn -> {
            int[] actuales = buscarReferencias(conn, dto.getId());
            if (actuales == null) {
                return false;
            }
            int idAdoptanteActual = actuales[0];
            int idMascotaActual = actuales[1];
            int idMascotaNueva = dto.getMascota().getId();

            // 1) Datos del adoptante (se reflejan en todas sus adopciones).
            AdoptanteDTO adoptante = dto.getAdoptante();
            adoptante.setId(idAdoptanteActual);
            adoptanteDAO.actualizar(conn, adoptante);

            // 2) Cambio de mascota: se reserva la nueva y se libera la anterior.
            if (idMascotaNueva != idMascotaActual) {
                if (!mascotaDAO.reservar(conn, idMascotaNueva)) {
                    throw new SQLException("La mascota seleccionada ya no está disponible");
                }
                mascotaDAO.liberar(conn, idMascotaActual);
            }

            // 3) La adopcion en si.
            try (PreparedStatement ps = conn.prepareStatement(
                    "UPDATE adopcion SET id_mascota = ?, fecha = ? WHERE id = ?")) {
                ps.setInt(1, idMascotaNueva);
                ps.setDate(2, Date.valueOf(dto.getFecha()));
                ps.setInt(3, dto.getId());
                return ps.executeUpdate() > 0;
            }
        });
    }

    @Override
    public boolean eliminar(Integer id) throws DAOException {
        return ejecutarEnTransaccion("eliminar adopción", conn -> {
            int[] referencias = buscarReferencias(conn, id);
            if (referencias == null) {
                return false;
            }
            int idAdoptante = referencias[0];
            int idMascota = referencias[1];

            try (PreparedStatement ps = conn.prepareStatement("DELETE FROM adopcion WHERE id = ?")) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
            // La mascota vuelve a estar disponible para adoptar.
            mascotaDAO.liberar(conn, idMascota);
            // Si el adoptante ya no tiene adopciones, se elimina para no dejar registros huerfanos.
            if (adoptanteDAO.contarAdopciones(conn, idAdoptante) == 0) {
                adoptanteDAO.eliminar(conn, idAdoptante);
            }
            return true;
        });
    }

    /** Si el DNI ya existe se actualizan sus datos; si no, se da de alta. Devuelve el id. */
    private int guardarAdoptante(Connection conn, AdoptanteDTO adoptante) throws SQLException {
        Optional<AdoptanteDTO> existente = adoptanteDAO.buscarPorDni(conn, adoptante.getDni());
        if (existente.isPresent()) {
            adoptante.setId(existente.get().getId());
            adoptanteDAO.actualizar(conn, adoptante);
            return adoptante.getId();
        }
        int id = adoptanteDAO.insertar(conn, adoptante);
        adoptante.setId(id);
        return id;
    }

    /** @return {idAdoptante, idMascota} de la adopcion (bloqueando la fila), o null si no existe. */
    private int[] buscarReferencias(Connection conn, int idAdopcion) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT id_adoptante, id_mascota FROM adopcion WHERE id = ? FOR UPDATE")) {
            ps.setInt(1, idAdopcion);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? new int[]{rs.getInt("id_adoptante"), rs.getInt("id_mascota")} : null;
            }
        }
    }

    private AdopcionDTO mapear(ResultSet rs) throws SQLException {
        EmpleadoDTO empleado = new EmpleadoDTO(rs.getInt("e_id"), rs.getString("e_nombre"),
                rs.getString("e_usuario"), null); // la contrasenia no viaja en el historial
        AdoptanteDTO adoptante = new AdoptanteDTO(rs.getInt("ad_id"), rs.getString("ad_nombre"),
                rs.getString("ad_dni"), rs.getInt("ad_edad"), rs.getString("ad_direccion"));
        MascotaDTO mascota = new MascotaDTO(rs.getInt("m_id"), rs.getString("m_nombre"), rs.getString("m_especie"),
                rs.getDate("m_fecha_nac").toLocalDate(), rs.getDouble("m_peso"), rs.getBoolean("m_disponible"));
        return new AdopcionDTO(rs.getInt("id"), rs.getDate("fecha").toLocalDate(), empleado, adoptante, mascota);
    }
}
