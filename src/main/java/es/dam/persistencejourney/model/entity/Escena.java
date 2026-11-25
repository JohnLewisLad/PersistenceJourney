package es.dam.persistencejourney.model.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Escena narrativa con sus opciones y personajes presentes.
 */
public class Escena {

    private final long id;
    private String titulo;
    private String texto;
    private final List<Opcion> opciones;
    private final List<Personaje> personajes;

    public Escena(long id, String titulo, String texto) {
        this(id, titulo, texto, List.of(), List.of());
    }

    public Escena(long id, String titulo, String texto, List<Opcion> opciones, List<Personaje> personajes) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador de la escena debe ser positivo.");
        }
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título de la escena es obligatorio.");
        }
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto de la escena es obligatorio.");
        }
        if (opciones == null || personajes == null) {
            throw new IllegalArgumentException("Las colecciones de la escena son obligatorias.");
        }

        this.id = id;
        this.titulo = titulo;
        this.texto = texto;
        this.opciones = new ArrayList<>(opciones);
        this.personajes = new ArrayList<>(personajes);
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

    public List<Opcion> getOpciones() {
        return Collections.unmodifiableList(new ArrayList<>(opciones));
    }

    public List<Personaje> getPersonajes() {
        return Collections.unmodifiableList(new ArrayList<>(personajes));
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

    public void anadirOpcion(Opcion opcion) {
        if (opcion == null) {
            throw new IllegalArgumentException("La opción es obligatoria.");
        }
        opciones.add(opcion);
    }

    public void anadirPersonaje(Personaje personaje) {
        if (personaje == null) {
            throw new IllegalArgumentException("El personaje es obligatorio.");
        }
        personajes.add(personaje);
    }
}
