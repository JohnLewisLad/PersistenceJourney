package es.dam.persistencejourney.model.entity;

/**
 * Textos de una escena en un idioma concreto.
 */
public class EscenaTexto {

    private final Idioma idioma;
    private String titulo;
    private String descripcion;

    public EscenaTexto(Idioma idioma, String titulo, String descripcion) {
        if (idioma == null) {
            throw new IllegalArgumentException("El idioma es obligatorio.");
        }
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título de la escena es obligatorio.");
        }
        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("La descripción de la escena es obligatoria.");
        }

        this.idioma = idioma;
        this.titulo = titulo;
        this.descripcion = descripcion;
    }

    public Idioma getIdioma() {
        return idioma;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título de la escena es obligatorio.");
        }
        this.titulo = titulo;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("La descripción de la escena es obligatoria.");
        }
        this.descripcion = descripcion;
    }
}
