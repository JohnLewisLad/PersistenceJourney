package es.dam.persistencejourney.exception;

/**
 * Error al recuperar un texto que no existe en el idioma solicitado ni en español.
 */
public class TraduccionException extends Exception {

    private static final long serialVersionUID = 1L;

    public TraduccionException(String mensaje) {
        super(mensaje);
    }

    public TraduccionException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
