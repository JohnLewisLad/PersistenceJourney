package es.dam.persistencejourney.model.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import es.dam.persistencejourney.exception.TraduccionException;
import es.dam.persistencejourney.model.condition.Condicion;

/**
 * Decisión que puede tomar el jugador en una escena.
 */
public class Opcion {

    private final long id;
    private final Destino destino;
    private OpcionEfecto opcionEfecto;
    private final List<OpcionTexto> traducciones;
    private final List<OpcionCondicionObjeto> condicionesObjeto;
    private OpcionCondicionReputacion condicionReputacion;

    public Opcion(long id, Destino destino) {
        this(id, destino, null, List.of());
    }

    public Opcion(long id, Destino destino, List<OpcionTexto> traducciones) {
        this(id, destino, null, traducciones);
    }

    public Opcion(long id, Destino destino, OpcionEfecto opcionEfecto, List<OpcionTexto> traducciones) {
        this(id, destino, opcionEfecto, traducciones, List.of(), null);
    }

    public Opcion(long id, Destino destino, OpcionEfecto opcionEfecto, List<OpcionTexto> traducciones,
                  List<OpcionCondicionObjeto> condicionesObjeto, OpcionCondicionReputacion condicionReputacion) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador de la opción debe ser positivo.");
        }
        if (destino == null) {
            throw new IllegalArgumentException("El destino de la opción es obligatorio.");
        }
        if (traducciones == null) {
            throw new IllegalArgumentException("Las traducciones de la opción son obligatorias.");
        }
        if (condicionesObjeto == null) {
            throw new IllegalArgumentException("Las condiciones de objeto son obligatorias.");
        }
        validarOpcionEfecto(id, opcionEfecto);

        this.id = id;
        this.destino = destino;
        this.opcionEfecto = opcionEfecto;
        this.traducciones = new ArrayList<>();
        this.condicionesObjeto = new ArrayList<>();
        this.condicionReputacion = null;
        for (OpcionTexto traduccion : traducciones) {
            anadirTraduccion(traduccion);
        }
        for (OpcionCondicionObjeto condicion : condicionesObjeto) {
            anadirCondicionObjeto(condicion);
        }
        establecerCondicionReputacion(condicionReputacion);
    }

    public long getId() {
        return id;
    }

    public Destino getDestino() {
        return destino;
    }

    public OpcionEfecto getOpcionEfecto() {
        return opcionEfecto;
    }

    public Efecto getEfecto() {
        return opcionEfecto == null ? null : opcionEfecto.getEfecto();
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

    public void establecerOpcionEfecto(OpcionEfecto opcionEfecto) {
        validarOpcionEfecto(id, opcionEfecto);
        this.opcionEfecto = opcionEfecto;
    }

    public void establecerEfecto(Efecto efecto) {
        establecerOpcionEfecto(efecto == null ? null : new OpcionEfecto(id, efecto));
    }

    public List<OpcionCondicionObjeto> getCondicionesObjeto() {
        return Collections.unmodifiableList(new ArrayList<>(condicionesObjeto));
    }

    public OpcionCondicionReputacion getCondicionReputacion() {
        return condicionReputacion;
    }

    public void anadirCondicionObjeto(OpcionCondicionObjeto condicion) {
        validarCondicionObjeto(condicion);
        for (OpcionCondicionObjeto existente : condicionesObjeto) {
            if (existente.getObjeto().getId() == condicion.getObjeto().getId()) {
                throw new IllegalArgumentException("La opción ya tiene una condición para el objeto "
                        + condicion.getObjeto().getNombre() + ".");
            }
        }
        condicionesObjeto.add(condicion);
    }

    public void establecerCondicionReputacion(OpcionCondicionReputacion condicion) {
        if (condicion != null) {
            validarCondicionReputacion(condicion);
        }
        this.condicionReputacion = condicion;
    }

    public boolean esDisponible(Inventario inventario, Condicion condicion) {
        if (inventario == null || condicion == null) {
            throw new IllegalArgumentException("El inventario y la condición son obligatorios.");
        }
        for (OpcionCondicionObjeto requisito : condicionesObjeto) {
            if (!requisito.cumple(inventario)) {
                return false;
            }
        }
        return condicionReputacion == null || condicionReputacion.cumple(condicion);
    }

    private void validarOpcionEfecto(long idOpcion, OpcionEfecto asociacion) {
        if (asociacion != null && asociacion.getIdOpcion() != idOpcion) {
            throw new IllegalArgumentException("La asociación de efecto no corresponde a la opción " + idOpcion + ".");
        }
    }

    private void validarCondicionObjeto(OpcionCondicionObjeto condicion) {
        if (condicion == null) {
            throw new IllegalArgumentException("La condición de objeto es obligatoria.");
        }
        if (condicion.getIdOpcion() != id) {
            throw new IllegalArgumentException("La condición de objeto no corresponde a la opción " + id + ".");
        }
    }

    private void validarCondicionReputacion(OpcionCondicionReputacion condicion) {
        if (condicion.getIdOpcion() != id) {
            throw new IllegalArgumentException("La condición de reputación no corresponde a la opción " + id + ".");
        }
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
