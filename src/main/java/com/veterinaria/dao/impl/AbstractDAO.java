package com.veterinaria.dao.impl;

import com.veterinaria.database.DatabaseManager;
import com.veterinaria.exception.DAOException;

import java.sql.Connection;
import java.sql.SQLException;

/**
  Base de los DAO JDBC: obtiene conexiones del Singleton DatabaseManager,
 cierra recursos y traduce SQLException a DAOException.
 */
abstract class AbstractDAO {

    // Ejecuta una operacion con su propia conexion en modo auto-commit. //
    protected <R> R ejecutar(String descripcion, OperacionJdbc<R> operacion) throws DAOException {
        try (Connection conn = DatabaseManager.getInstance().getConnection()) {
            return operacion.ejecutar(conn);
        } catch (SQLException e) {
            throw new DAOException("Error al " + descripcion + ": " + e.getMessage(), e);
        }
    }

    // Ejecuta varias sentencias como una unica transaccion: o se aplican todas o ninguna. //
    protected <R> R ejecutarEnTransaccion(String descripcion, OperacionJdbc<R> operacion) throws DAOException {
        Connection conn = null;
        try {
            conn = DatabaseManager.getInstance().getConnection();
            conn.setAutoCommit(false);
            R resultado = operacion.ejecutar(conn);
            conn.commit();
            return resultado;
        } catch (SQLException e) {
            rollback(conn);
            throw new DAOException("Error al " + descripcion + ": " + e.getMessage(), e);
        } catch (RuntimeException e) {
            rollback(conn);
            throw e;
        } finally {
            cerrar(conn);
        }
    }

    private void rollback(Connection conn) {
        if (conn != null) {
            try {
                conn.rollback();
            } catch (SQLException ignored) {
                // La transaccion ya fallo; se informa el error original.
            }
        }
    }

    private void cerrar(Connection conn) {
        if (conn != null) {
            try {
                conn.setAutoCommit(true);
                conn.close();
            } catch (SQLException ignored) {
                // Nada mas que hacer al cerrar.
            }
        }
    }
}
