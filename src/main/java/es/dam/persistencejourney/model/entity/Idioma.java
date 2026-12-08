package es.dam.persistencejourney.model.entity;

/**
 * Idioma disponible para los textos de la aplicación.
 */
public class Idioma {

    public static final Idioma ESPANOL = new Idioma(1, "ES", "Español");
    public static final Idioma INGLES = new Idioma(2, "EN", "Inglés");

    private final long id;
    private final String codigo;
    private final String nombre;

    public Idioma(long id, String codigo, String nombre) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador del idioma debe ser positivo.");
        }
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código del idioma es obligatorio.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del idioma es obligatorio.");
        }

        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public long getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }
}
