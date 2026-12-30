package es.dam.persistencejourney.model.entity;

/**
 * Variación de salud producida por un efecto (positiva o negativa).
 */
public class EfectoSalud {

    private final int variacion;

    public EfectoSalud(int variacion) {
        this.variacion = variacion;
    }

    public int getVariacion() {
        return variacion;
    }
}
