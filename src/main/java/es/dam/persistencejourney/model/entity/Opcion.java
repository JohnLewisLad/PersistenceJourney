package es.dam.persistencejourney.model.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Decisión que puede tomar el jugador en una escena.
 */
public class Opcion {

    private final long id;
    private String texto;
    private final Destino destino;
    private final List<Efecto> efectos;

    public Opcion(long id, String texto, Destino destino) {
        this(id, texto, destino, List.of());
    }

    public Opcion(long id, String texto, Destino destino, List<Efecto> efectos) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador de la opción debe ser positivo.");
        }
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto de la opción es obligatorio.");
        }
        if (destino == null) {
            throw new IllegalArgumentException("El destino de la opción es obligatorio.");
        }
        if (efectos == null) {
            throw new IllegalArgumentException("La colección de efectos es obligatoria.");
        }
        for (Efecto efecto : efectos) {
            if (efecto == null) {
                throw new IllegalArgumentException("Los efectos no pueden ser nulos.");
            }
        }

        this.id = id;
        this.texto = texto;
        this.destino = destino;
        this.efectos = new ArrayList<>(efectos);
    }

    public long getId() {
        return id;
    }

    public String getTexto() {
        return texto;
    }

    public Destino getDestino() {
        return destino;
    }

    public List<Efecto> getEfectos() {
        return Collections.unmodifiableList(new ArrayList<>(efectos));
    }

    public void setTexto(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto de la opción es obligatorio.");
        }
        this.texto = texto;
    }

    public void anadirEfecto(Efecto efecto) {
        if (efecto == null) {
            throw new IllegalArgumentException("El efecto es obligatorio.");
        }
        efectos.add(efecto);
    }
}
