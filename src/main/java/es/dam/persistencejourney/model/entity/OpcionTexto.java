package es.dam.persistencejourney.model.entity;

/**
 * Textos de una opción en un idioma concreto.
 */
public class OpcionTexto {

    private final Idioma idioma;
    private String descripcion;
    private String ayuda;

    public OpcionTexto(Idioma idioma, String descripcion, String ayuda) {
        if (idioma == null) {
            throw new IllegalArgumentException("El idioma es obligatorio.");
        }
        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("La descripción de la opción es obligatoria.");
        }
        if (ayuda == null || ayuda.isBlank()) {
            throw new IllegalArgumentException("La ayuda de la opción es obligatoria.");
        }

        this.idioma = idioma;
        this.descripcion = descripcion;
        this.ayuda = ayuda;
    }

    public Idioma getIdioma() {
        return idioma;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getAyuda() {
        return ayuda;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("La descripción de la opción es obligatoria.");
        }
        this.descripcion = descripcion;
    }

    public void setAyuda(String ayuda) {
        if (ayuda == null || ayuda.isBlank()) {
            throw new IllegalArgumentException("La ayuda de la opción es obligatoria.");
        }
        this.ayuda = ayuda;
    }
}
