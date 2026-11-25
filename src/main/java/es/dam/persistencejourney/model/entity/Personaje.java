package es.dam.persistencejourney.model.entity;

/**
 * Personaje que puede aparecer en las escenas de la novela.
 */
public class Personaje {

    private final long id;
    private String nombre;
    private String descripcion;

    public Personaje(long id, String nombre, String descripcion) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador del personaje debe ser positivo.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del personaje es obligatorio.");
        }
        if (descripcion == null) {
            throw new IllegalArgumentException("La descripción del personaje es obligatoria.");
        }

        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del personaje es obligatorio.");
        }
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null) {
            throw new IllegalArgumentException("La descripción del personaje es obligatoria.");
        }
        this.descripcion = descripcion;
    }
}
