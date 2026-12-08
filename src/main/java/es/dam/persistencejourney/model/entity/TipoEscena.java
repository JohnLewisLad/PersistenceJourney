package es.dam.persistencejourney.model.entity;

/**
 * Tipo al que pertenece una escena narrativa.
 */
public class TipoEscena {

    private final long id;
    private String nombre;

    public TipoEscena(long id, String nombre) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador del tipo de escena debe ser positivo.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del tipo de escena es obligatorio.");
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
            throw new IllegalArgumentException("El nombre del tipo de escena es obligatorio.");
        }
        this.nombre = nombre;
    }
}
