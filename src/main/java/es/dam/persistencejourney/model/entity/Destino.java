package es.dam.persistencejourney.model.entity;

/**
 * Escena a la que conduce una opción.
 */
public class Destino {

    private final long idEscenaDestino;

    public Destino(long idEscenaDestino) {
        if (idEscenaDestino <= 0) {
            throw new IllegalArgumentException("El identificador de la escena de destino debe ser positivo.");
        }

        this.idEscenaDestino = idEscenaDestino;
    }

    public long getIdEscenaDestino() {
        return idEscenaDestino;
    }
}
