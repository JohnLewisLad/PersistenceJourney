package es.dam.persistencejourney.model.entity;

/**
 * Cambio de reputación producido por un efecto.
 */
public class EfectoReputacion {

    private final Reputacion reputacion;

    public EfectoReputacion(Reputacion reputacion) {
        if (reputacion == null) {
            throw new IllegalArgumentException("La reputación es obligatoria.");
        }
        this.reputacion = reputacion;
    }

    public Reputacion getReputacion() {
        return reputacion;
    }
}
