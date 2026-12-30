package es.dam.persistencejourney.model.entity;

/**
 * Asociación entre una opción y el efecto reutilizable que le corresponde.
 */
public class OpcionEfecto {

    private final long idOpcion;
    private final Efecto efecto;

    public OpcionEfecto(long idOpcion, Efecto efecto) {
        if (idOpcion <= 0) {
            throw new IllegalArgumentException("El identificador de la opción debe ser positivo.");
        }
        if (efecto == null) {
            throw new IllegalArgumentException("El efecto es obligatorio.");
        }

        this.idOpcion = idOpcion;
        this.efecto = efecto;
    }

    public long getIdOpcion() {
        return idOpcion;
    }

    public Efecto getEfecto() {
        return efecto;
    }
}
