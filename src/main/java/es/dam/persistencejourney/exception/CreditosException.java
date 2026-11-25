package es.dam.persistencejourney.exception;

/**
 * Error al leer o interpretar el documento XML de créditos.
 */
public class CreditosException extends Exception {

    private static final long serialVersionUID = 1L;

    public CreditosException(String mensaje) {
        super(mensaje);
    }

    public CreditosException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
