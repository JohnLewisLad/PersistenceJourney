package es.dam.persistencejourney.model.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Escena narrativa con su tipo y sus opciones.
 */
public class Escena {

    private final long id;
    private String titulo;
    private String texto;
    private TipoEscena tipoEscena;
    private final List<Opcion> opciones;

    public Escena(long id, String titulo, String texto, TipoEscena tipoEscena) {
        this(id, titulo, texto, tipoEscena, List.of());
    }

    public Escena(long id, String titulo, String texto, TipoEscena tipoEscena, List<Opcion> opciones) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador de la escena debe ser positivo.");
        }
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título de la escena es obligatorio.");
        }
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto de la escena es obligatorio.");
        }
        if (tipoEscena == null) {
            throw new IllegalArgumentException("El tipo de escena es obligatorio.");
        }
        if (opciones == null) {
            throw new IllegalArgumentException("La colección de opciones es obligatoria.");
        }

        this.id = id;
        this.titulo = titulo;
        this.texto = texto;
        this.tipoEscena = tipoEscena;
        this.opciones = new ArrayList<>(opciones);
    }

    public long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getTexto() {
        return texto;
    }

    public TipoEscena getTipoEscena() {
        return tipoEscena;
    }

    public List<Opcion> getOpciones() {
        return Collections.unmodifiableList(new ArrayList<>(opciones));
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título de la escena es obligatorio.");
        }
        this.titulo = titulo;
    }

    public void setTexto(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto de la escena es obligatorio.");
        }
        this.texto = texto;
    }

    public void setTipoEscena(TipoEscena tipoEscena) {
        if (tipoEscena == null) {
            throw new IllegalArgumentException("El tipo de escena es obligatorio.");
        }
        this.tipoEscena = tipoEscena;
    }

    public void anadirOpcion(Opcion opcion) {
        if (opcion == null) {
            throw new IllegalArgumentException("La opción es obligatoria.");
        }
        opciones.add(opcion);
    }
}
