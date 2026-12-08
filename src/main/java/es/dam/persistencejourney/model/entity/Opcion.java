package es.dam.persistencejourney.model.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import es.dam.persistencejourney.exception.TraduccionException;

/**
 * Decisión que puede tomar el jugador en una escena.
 */
public class Opcion {

    private final long id;
    private final Destino destino;
    private final List<Efecto> efectos;
    private final List<OpcionTexto> traducciones;

    public Opcion(long id, Destino destino) {
        this(id, destino, List.of(), List.of());
    }

    public Opcion(long id, Destino destino, List<Efecto> efectos, List<OpcionTexto> traducciones) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador de la opción debe ser positivo.");
        }
        if (destino == null) {
            throw new IllegalArgumentException("El destino de la opción es obligatorio.");
        }
        if (efectos == null || traducciones == null) {
            throw new IllegalArgumentException("Las colecciones de la opción son obligatorias.");
        }
        for (Efecto efecto : efectos) {
            if (efecto == null) {
                throw new IllegalArgumentException("Los efectos no pueden ser nulos.");
            }
        }

        this.id = id;
        this.destino = destino;
        this.efectos = new ArrayList<>(efectos);
        this.traducciones = new ArrayList<>();
        for (OpcionTexto traduccion : traducciones) {
            anadirTraduccion(traduccion);
        }
    }

    public long getId() {
        return id;
    }

    public Destino getDestino() {
        return destino;
    }

    public List<Efecto> getEfectos() {
        return Collections.unmodifiableList(new ArrayList<>(efectos));
    }

    public List<OpcionTexto> getTraducciones() {
        return Collections.unmodifiableList(new ArrayList<>(traducciones));
    }

    public void anadirTraduccion(OpcionTexto traduccion) {
        if (traduccion == null) {
            throw new IllegalArgumentException("La traducción es obligatoria.");
        }
        if (buscarTraduccion(traduccion.getIdioma()) != null) {
            throw new IllegalArgumentException("La opción ya tiene una traducción para el idioma "
                    + traduccion.getIdioma().getCodigo() + ".");
        }
        traducciones.add(traduccion);
    }

    public boolean tieneTraduccion(Idioma idioma) {
        if (idioma == null) {
            throw new IllegalArgumentException("El idioma es obligatorio.");
        }
        return buscarTraduccion(idioma) != null;
    }

    public OpcionTexto obtenerTraduccion(Idioma idioma) throws TraduccionException {
        if (idioma == null) {
            throw new IllegalArgumentException("El idioma es obligatorio.");
        }

        OpcionTexto traduccion = buscarTraduccion(idioma);
        if (traduccion != null) {
            return traduccion;
        }

        if (!mismoIdioma(idioma, Idioma.ESPANOL)) {
            traduccion = buscarTraduccion(Idioma.ESPANOL);
            if (traduccion != null) {
                return traduccion;
            }
        }

        throw new TraduccionException("No hay traducción disponible para la opción " + id
                + " en el idioma " + idioma.getCodigo() + " ni en español.");
    }

    public void anadirEfecto(Efecto efecto) {
        if (efecto == null) {
            throw new IllegalArgumentException("El efecto es obligatorio.");
        }
        efectos.add(efecto);
    }

    private OpcionTexto buscarTraduccion(Idioma idioma) {
        for (OpcionTexto traduccion : traducciones) {
            if (mismoIdioma(traduccion.getIdioma(), idioma)) {
                return traduccion;
            }
        }
        return null;
    }

    private boolean mismoIdioma(Idioma primero, Idioma segundo) {
        return primero != null && segundo != null && primero.getId() == segundo.getId();
    }
}
