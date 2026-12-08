package es.dam.persistencejourney.model.condition;

import es.dam.persistencejourney.model.entity.Reputacion;

/**
 * Estado de salud y reputación del personaje jugador.
 */
public class Condicion {

    private int salud;
    private Reputacion reputacion;

    public Condicion(int salud, Reputacion reputacion) {
        validarSalud(salud);
        if (reputacion == null) {
            throw new IllegalArgumentException("La reputación es obligatoria.");
        }

        this.salud = salud;
        this.reputacion = reputacion;
    }

    public int getSalud() {
        return salud;
    }

    public Reputacion getReputacion() {
        return reputacion;
    }

    public void setSalud(int salud) {
        validarSalud(salud);
        this.salud = salud;
    }

    public void setReputacion(Reputacion reputacion) {
        if (reputacion == null) {
            throw new IllegalArgumentException("La reputación es obligatoria.");
        }
        this.reputacion = reputacion;
    }

    private void validarSalud(int salud) {
        if (salud < 0) {
            throw new IllegalArgumentException("La salud no puede ser negativa.");
        }
    }
}
