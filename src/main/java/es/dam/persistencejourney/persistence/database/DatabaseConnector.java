package es.dam.persistencejourney.persistence.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Conector JDBC para la base de datos SQLite embebida de PersistenceJourney.
 */
public class DatabaseConnector {

    private static final String DRIVER = "org.sqlite.JDBC";
    private static final String URL_POR_DEFECTO = "jdbc:sqlite:persistence_journey.db";

    private final String url;

    public DatabaseConnector() {
        this(URL_POR_DEFECTO);
    }

    public DatabaseConnector(String url) {
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("La URL de la base de datos es obligatoria.");
        }
        this.url = url;
    }

    public Connection obtenerConexion() throws SQLException {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se ha encontrado el driver JDBC de SQLite (Xerial).", e);
        }
        Connection conexion = DriverManager.getConnection(url);
        try (Statement statement = conexion.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");	// Esta es la activacion de foreig_keys más importante; otras son redundantes "por si acaso"
        }
        return conexion;
    }

    public String getUrl() {
        return url;
    }
}
