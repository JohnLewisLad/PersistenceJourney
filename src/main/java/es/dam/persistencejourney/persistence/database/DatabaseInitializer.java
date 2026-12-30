package es.dam.persistencejourney.persistence.database;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.stream.Collectors;

/**
 * Inicializa la base de datos SQLite ejecutando el script {@code schema.sql}.
 */
public class DatabaseInitializer {

    private static final String RUTA_SCHEMA = "/schema.sql";

    private final DatabaseConnector connector;
    private final String rutaSchema;

    public DatabaseInitializer(DatabaseConnector connector) {
        this(connector, RUTA_SCHEMA);
    }

    public DatabaseInitializer(DatabaseConnector connector, String rutaSchema) {
        if (connector == null) {
            throw new IllegalArgumentException("El conector de base de datos es obligatorio.");
        }
        if (rutaSchema == null || rutaSchema.isBlank()) {
            throw new IllegalArgumentException("La ruta del esquema es obligatoria.");
        }
        this.connector = connector;
        this.rutaSchema = rutaSchema;
    }

    public void inicializar() throws SQLException, IOException {
        String script = leerScript();

        try (Connection conexion = connector.obtenerConexion();
             Statement statement = conexion.createStatement()) {
            for (String sentencia : script.split(";")) {
                String sql = limpiarSentencia(sentencia);
                if (!sql.isEmpty()) {
                    statement.execute(sql);
                }
            }
        }
    }

    private String leerScript() throws IOException {
        try (InputStream entrada = DatabaseInitializer.class.getResourceAsStream(rutaSchema)) {
            if (entrada == null) {
                throw new IOException("No se encuentra el esquema SQL en el classpath: " + rutaSchema);
            }
            try (BufferedReader lector = new BufferedReader(
                    new InputStreamReader(entrada, StandardCharsets.UTF_8))) {
                return lector.lines()
                        .map(String::trim)
                        .filter(linea -> !linea.isEmpty() && !linea.startsWith("--"))
                        .collect(Collectors.joining("\n"));
            }
        }
    }

    private String limpiarSentencia(String sentencia) {
        StringBuilder resultado = new StringBuilder();
        for (String linea : sentencia.split("\\R")) {
            String recortada = linea.trim();
            if (recortada.isEmpty() || recortada.startsWith("--")) {
                continue;
            }
            if (!resultado.isEmpty()) {
                resultado.append(' ');
            }
            resultado.append(recortada);
        }
        return resultado.toString().trim();
    }
}
