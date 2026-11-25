package es.dam.persistencejourney.model.entity;

/**
 * Objeto que puede encontrarse o utilizarse durante la aventura.
 */
public class Objeto {

    private final long id;
    private String nombre;
    private String descripcion;

    public Objeto(long id, String nombre, String descripcion) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador del objeto debe ser positivo.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del objeto es obligatorio.");
        }
        if (descripcion == null) {
            throw new IllegalArgumentException("La descripción del objeto es obligatoria.");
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
            throw new IllegalArgumentException("El nombre del objeto es obligatorio.");
        }
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null) {
            throw new IllegalArgumentException("La descripción del objeto es obligatoria.");
        }
        this.descripcion = descripcion;
    }
}
