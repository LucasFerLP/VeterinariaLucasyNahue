package com.veterinaria.database;

import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * es un Singleton que centraliza la configuracion de la conexion JDBC y Solo lo usan las clases DAO: fuera de ellas no hay codigo que toque la base.
 */
public final class DatabaseManager {
    private static final String NOMBRE_BASE = "veterinaria_db";
    private static final String USUARIO = "sa";
    private static final String PASSWORD = "";

    private static DatabaseManager instance;
    private final String url;

    private DatabaseManager() {
        this.url = System.getProperty("veterinaria.db.url", urlPorDefecto());
        inicializarEsquema();
    }

    /**
     * La base se guarda en la carpeta del programa y no en la carpeta desde donde se lo lanza
     * (si se abre "como administrador", Windows lo lanza desde C:\Windows\System32).
     */
    private static String urlPorDefecto() {
        String ruta = carpetaDelPrograma().resolve(NOMBRE_BASE).toString().replace('\\', '/');
        return "jdbc:h2:" + ruta + ";AUTO_SERVER=TRUE";
    }

    /** Carpeta del jar; si se corre desde target/ o target/classes (Maven o el IDE), la raiz del proyecto. */
    private static Path carpetaDelPrograma() {
        try {
            Path origen = Paths.get(DatabaseManager.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            Path carpeta = Files.isDirectory(origen) ? origen : origen.getParent();
            if (carpeta.getFileName() != null && carpeta.getFileName().toString().equals("classes")) {
                carpeta = carpeta.getParent();
            }
            if (carpeta.getFileName() != null && carpeta.getFileName().toString().equals("target")) {
                carpeta = carpeta.getParent();
            }
            return carpeta;
        } catch (URISyntaxException | RuntimeException e) {
            return Paths.get("").toAbsolutePath();
        }
    }

    public static synchronized DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, USUARIO, PASSWORD);
    }

    public String getUrl() {
        return url;
    }

    private void inicializarEsquema() {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS empleado ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY,"
                    + "nombre VARCHAR(100) NOT NULL,"
                    + "usuario VARCHAR(50) NOT NULL UNIQUE,"
                    + "password VARCHAR(100) NOT NULL)");
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS adoptante ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY,"
                    + "nombre VARCHAR(100) NOT NULL,"
                    + "edad INT NOT NULL,"
                    + "dni VARCHAR(20) NOT NULL UNIQUE,"
                    + "direccion VARCHAR(200) NOT NULL)");
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS mascota ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY,"
                    + "nombre VARCHAR(100) NOT NULL,"
                    + "especie VARCHAR(50) NOT NULL,"
                    + "fecha_nacimiento DATE NOT NULL,"
                    + "peso DOUBLE NOT NULL,"
                    + "disponible BOOLEAN DEFAULT TRUE NOT NULL)");
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS adopcion ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY,"
                    + "id_empleado INT NOT NULL,"
                    + "id_adoptante INT NOT NULL,"
                    + "id_mascota INT NOT NULL,"
                    + "fecha DATE NOT NULL,"
                    + "FOREIGN KEY (id_empleado) REFERENCES empleado(id),"
                    + "FOREIGN KEY (id_adoptante) REFERENCES adoptante(id),"
                    + "FOREIGN KEY (id_mascota) REFERENCES mascota(id))");

            // Migracion de bases creadas con la version del parcial (sin columna "disponible").
           //marca como no disponibles las mascotas ya adoptadas.
            stmt.executeUpdate("ALTER TABLE mascota ADD COLUMN IF NOT EXISTS disponible BOOLEAN DEFAULT TRUE NOT NULL");
            stmt.executeUpdate("UPDATE mascota SET disponible = FALSE WHERE id IN (SELECT id_mascota FROM adopcion)");
            //si algo falla, lo atrapa y lo muestra con optionpanel
            cargarDatosIniciales(stmt);
        } catch (SQLException e) {
            throw new IllegalStateException("No se pudo inicializar la base de datos: " + e.getMessage(), e);
        }
    }

    /** Si la base esta vacia, carga un empleado administrador y algunas mascotas para adoptar. */
    private void cargarDatosIniciales(Statement stmt) throws SQLException {
        if (contar(stmt, "empleado") == 0) {
            stmt.executeUpdate("INSERT INTO empleado (nombre, usuario, password) "
                    + "VALUES ('Administrador', 'admin', 'admin')");
        }
        if (contar(stmt, "mascota") == 0) {
            stmt.executeUpdate("INSERT INTO mascota (nombre, especie, fecha_nacimiento, peso) VALUES "
                    + "('Firulais', 'Perro', DATE '2020-05-10', 12.5),"
                    + "('Luna', 'Perro', DATE '2022-01-20', 8.3),"
                    + "('Michi', 'Gato', DATE '2021-03-15', 4.2),"
                    + "('Pelusa', 'Gato', DATE '2023-06-02', 3.1),"
                    + "('Bunny', 'Conejo', DATE '2022-07-01', 2.1)");
        }
    }

    private int contar(Statement stmt, String tabla) throws SQLException {
        // "tabla" es siempre una constante interna, nunca dato del usuario.
        try (ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM " + tabla)) {
            rs.next();
            return rs.getInt(1);
        }
    }
}
