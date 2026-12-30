package es.dam.persistencejourney.model.entity;

/**
 * Requisito de un objeto en el inventario del jugador para que una opción esté disponible.
 */
public class OpcionCondicionObjeto {

    private final long idOpcion;
    private final Objeto objeto;
    private final int cantidadMinima;

    public OpcionCondicionObjeto(long idOpcion, Objeto objeto, int cantidadMinima) {
        if (idOpcion <= 0) {
            throw new IllegalArgumentException("El identificador de la opción debe ser positivo.");
        }
        if (objeto == null) {
            throw new IllegalArgumentException("El objeto es obligatorio.");
        }
        if (cantidadMinima <= 0) {
            throw new IllegalArgumentException("La cantidad mínima debe ser positiva.");
        }

        this.idOpcion = idOpcion;
        this.objeto = objeto;
        this.cantidadMinima = cantidadMinima;
    }

    public long getIdOpcion() {
        return idOpcion;
    }

    public Objeto getObjeto() {
        return objeto;
    }

    public int getCantidadMinima() {
        return cantidadMinima;
    }

    public boolean cumple(Inventario inventario) {
        if (inventario == null) {
            throw new IllegalArgumentException("El inventario es obligatorio.");
        }
        return inventario.obtenerCantidad(objeto.getId()) >= cantidadMinima;
    }
}
