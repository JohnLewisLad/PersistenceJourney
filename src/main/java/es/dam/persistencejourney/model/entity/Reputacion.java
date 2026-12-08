package es.dam.persistencejourney.model.entity;

/**
 * Nivel de reputación que puede tener la condición del jugador.
 */
public class Reputacion {

    public static final Reputacion BUENA = new Reputacion(1, "BUENA");
    public static final Reputacion NORMAL = new Reputacion(2, "NORMAL");
    public static final Reputacion MALA = new Reputacion(3, "MALA");

    private final long id;
    private final String nombre;

    public Reputacion(long id, String nombre) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador de la reputación debe ser positivo.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la reputación es obligatorio.");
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
}
