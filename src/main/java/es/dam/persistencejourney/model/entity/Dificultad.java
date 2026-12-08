package es.dam.persistencejourney.model.entity;

/**
 * Nivel de dificultad de una partida.
 */
public class Dificultad {

    private final long id;
    private String nombre;

    public Dificultad(long id, String nombre) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador de la dificultad debe ser positivo.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la dificultad es obligatorio.");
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
            throw new IllegalArgumentException("El nombre de la dificultad es obligatorio.");
        }
        this.nombre = nombre;
    }
}
