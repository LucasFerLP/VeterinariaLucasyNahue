package com.veterinaria.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    private static final String JDBC_URL = "jdbc:h2:./veterinaria_db;AUTO_SERVER=TRUE";
    private static final String USER = "sa";
    private static final String PASSWORD = "";
    private static DatabaseManager instance;

    private DatabaseManager() {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS empleado (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "nombre VARCHAR(100) NOT NULL," +
                    "usuario VARCHAR(50) NOT NULL UNIQUE," +
                    "password VARCHAR(100) NOT NULL" +
                    ")");
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS adoptante (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "nombre VARCHAR(100) NOT NULL," +
                    "edad INT NOT NULL," +
                    "dni VARCHAR(20) NOT NULL UNIQUE," +
                    "direccion VARCHAR(200) NOT NULL" +
                    ")");
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS mascota (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "nombre VARCHAR(100) NOT NULL," +
                    "especie VARCHAR(50) NOT NULL," +
                    "fecha_nacimiento DATE NOT NULL," +
                    "peso DOUBLE NOT NULL" +
                    ")");
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS adopcion (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "id_empleado INT NOT NULL," +
                    "id_adoptante INT NOT NULL," +
                    "id_mascota INT NOT NULL," +
                    "fecha DATE NOT NULL," +
                    "FOREIGN KEY (id_empleado) REFERENCES empleado(id)," +
                    "FOREIGN KEY (id_adoptante) REFERENCES adoptante(id)," +
                    "FOREIGN KEY (id_mascota) REFERENCES mascota(id)" +
                    ")");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
    }
} 