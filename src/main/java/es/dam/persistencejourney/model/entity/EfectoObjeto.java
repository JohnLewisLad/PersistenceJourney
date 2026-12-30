package es.dam.persistencejourney.model.entity;

import es.dam.persistencejourney.model.enums.OperacionObjeto;

/**
 * Cambio de inventario asociado a un efecto: recoger aumenta la cantidad y usar la disminuye.
 */
public class EfectoObjeto {

    private final Objeto objeto;
    private final OperacionObjeto operacion;
    private final int cantidad;

    public EfectoObjeto(Objeto objeto, OperacionObjeto operacion, int cantidad) {
        if (objeto == null || operacion == null) {
            throw new IllegalArgumentException("El objeto y la operación son obligatorios.");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva.");
        }

        this.objeto = objeto;
        this.operacion = operacion;
        this.cantidad = cantidad;
    }

    public Objeto getObjeto() {
        return objeto;
    }

    public OperacionObjeto getOperacion() {
        return operacion;
    }

    public int getCantidad() {
        return cantidad;
    }
}
