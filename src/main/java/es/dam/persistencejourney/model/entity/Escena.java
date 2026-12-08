package es.dam.persistencejourney.model.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import es.dam.persistencejourney.exception.TraduccionException;

/**
 * Escena narrativa con sus traducciones, su tipo y sus opciones.
 */
public class Escena {

    private final long id;
    private TipoEscena tipoEscena;
    private final List<EscenaTexto> traducciones;
    private final List<Opcion> opciones;

    public Escena(long id, TipoEscena tipoEscena) {
        this(id, tipoEscena, List.of(), List.of());
    }

    public Escena(long id, TipoEscena tipoEscena, List<EscenaTexto> traducciones, List<Opcion> opciones) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador de la escena debe ser positivo.");
        }
        if (tipoEscena == null) {
            throw new IllegalArgumentException("El tipo de escena es obligatorio.");
        }
        if (traducciones == null || opciones == null) {
            throw new IllegalArgumentException("Las colecciones de la escena son obligatorias.");
        }
        for (Opcion opcion : opciones) {
            if (opcion == null) {
                throw new IllegalArgumentException("Las opciones no pueden ser nulas.");
            }
        }

        this.id = id;
        this.tipoEscena = tipoEscena;
        this.traducciones = new ArrayList<>();
        for (EscenaTexto traduccion : traducciones) {
            anadirTraduccion(traduccion);
        }
        this.opciones = new ArrayList<>(opciones);
    }

    public long getId() {
        return id;
    }

    public TipoEscena getTipoEscena() {
        return tipoEscena;
    }

    public List<EscenaTexto> getTraducciones() {
        return Collections.unmodifiableList(new ArrayList<>(traducciones));
    }

    public List<Opcion> getOpciones() {
        return Collections.unmodifiableList(new ArrayList<>(opciones));
    }

    public void setTipoEscena(TipoEscena tipoEscena) {
        if (tipoEscena == null) {
            throw new IllegalArgumentException("El tipo de escena es obligatorio.");
        }
        this.tipoEscena = tipoEscena;
    }

    public void anadirTraduccion(EscenaTexto traduccion) {
        if (traduccion == null) {
            throw new IllegalArgumentException("La traducción es obligatoria.");
        }
        if (buscarTraduccion(traduccion.getIdioma()) != null) {
            throw new IllegalArgumentException("La escena ya tiene una traducción para el idioma "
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

    public EscenaTexto obtenerTraduccion(Idioma idioma) throws TraduccionException {
        if (idioma == null) {
            throw new IllegalArgumentException("El idioma es obligatorio.");
        }

        EscenaTexto traduccion = buscarTraduccion(idioma);
        if (traduccion != null) {
            return traduccion;
        }

        if (!mismoIdioma(idioma, Idioma.ESPANOL)) {
            traduccion = buscarTraduccion(Idioma.ESPANOL);
            if (traduccion != null) {
                return traduccion;
            }
        }

        throw new TraduccionException("No hay traducción disponible para la escena " + id
                + " en el idioma " + idioma.getCodigo() + " ni en español.");
    }

    public void anadirOpcion(Opcion opcion) {
        if (opcion == null) {
            throw new IllegalArgumentException("La opción es obligatoria.");
        }
        opciones.add(opcion);
    }

    private EscenaTexto buscarTraduccion(Idioma idioma) {
        for (EscenaTexto traduccion : traducciones) {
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
