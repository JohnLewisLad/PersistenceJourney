package es.dam.persistencejourney.model.entity;

/**
 * Tipo que describe qué modifica un efecto.
 */
public class TipoEfecto {

    private final long id;
    private String nombre;

    public TipoEfecto(long id, String nombre) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador del tipo de efecto debe ser positivo.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del tipo de efecto es obligatorio.");
        }

        this.id = id;
        this.nombre = nombre;
    }

    public long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del tipo de efecto es obligatorio.");
        }
        this.nombre = nombre;
    }
}
