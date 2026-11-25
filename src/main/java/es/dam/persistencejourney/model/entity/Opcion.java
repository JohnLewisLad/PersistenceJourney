package es.dam.persistencejourney.model.entity;

/**
 * Decisión que puede tomar el jugador en una escena.
 */
public class Opcion {

    private final long id;
    private String texto;
    private final long idEscenaDestino;

    public Opcion(long id, String texto, long idEscenaDestino) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador de la opción debe ser positivo.");
        }
        if (idEscenaDestino <= 0) {
            throw new IllegalArgumentException("El identificador de la escena de destino debe ser positivo.");
        }
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto de la opción es obligatorio.");
        }

        this.id = id;
        this.texto = texto;
        this.idEscenaDestino = idEscenaDestino;
    }

    public long getId() {
        return id;
    }

    public String getTexto() {
        return texto;
    }

    public long getIdEscenaDestino() {
        return idEscenaDestino;
    }

    public void setTexto(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto de la opción es obligatorio.");
        }
        this.texto = texto;
    }
}
