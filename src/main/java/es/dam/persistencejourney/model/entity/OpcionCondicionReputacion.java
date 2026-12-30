package es.dam.persistencejourney.model.entity;

import es.dam.persistencejourney.model.condition.Condicion;

/**
 * Requisito de reputación exacta del jugador para que una opción esté disponible.
 */
public class OpcionCondicionReputacion {

    private final long idOpcion;
    private final Reputacion reputacion;

    public OpcionCondicionReputacion(long idOpcion, Reputacion reputacion) {
        if (idOpcion <= 0) {
            throw new IllegalArgumentException("El identificador de la opción debe ser positivo.");
        }
        if (reputacion == null) {
            throw new IllegalArgumentException("La reputación es obligatoria.");
        }

        this.idOpcion = idOpcion;
        this.reputacion = reputacion;
    }

    public long getIdOpcion() {
        return idOpcion;
    }

    public Reputacion getReputacion() {
        return reputacion;
    }

    public boolean cumple(Condicion condicion) {
        if (condicion == null) {
            throw new IllegalArgumentException("La condición es obligatoria.");
        }
        return condicion.getReputacion().getId() == reputacion.getId();
    }
}
