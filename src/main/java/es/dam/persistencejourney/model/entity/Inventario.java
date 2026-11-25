package es.dam.persistencejourney.model.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Objetos del jugador: una entrada por identificador y la cantidad acumulada de cada uno.
 */
public class Inventario {

    private final Map<Long, Objeto> objetos;
    private final Map<Long, Integer> cantidades;

    public Inventario() {
        this.objetos = new LinkedHashMap<>();
        this.cantidades = new HashMap<>();
    }

    public boolean anadir(Objeto objeto) {
        if (objeto == null) {
            throw new IllegalArgumentException("El objeto es obligatorio.");
        }

        long id = objeto.getId();
        if (objetos.containsKey(id)) {
            cantidades.put(id, cantidades.get(id) + 1);
            return false;
        }

        objetos.put(id, objeto);
        cantidades.put(id, 1);
        return true;
    }

    public void eliminar(long idObjeto) {
        validarId(idObjeto);

        Integer cantidad = cantidades.get(idObjeto);
        if (cantidad == null) {
            return;
        }
        if (cantidad == 1) {
            cantidades.remove(idObjeto);
            objetos.remove(idObjeto);
        } else {
            cantidades.put(idObjeto, cantidad - 1);
        }
    }

    public boolean contiene(long idObjeto) {
        validarId(idObjeto);
        return objetos.containsKey(idObjeto);
    }

    public int obtenerCantidad(long idObjeto) {
        validarId(idObjeto);
        return cantidades.getOrDefault(idObjeto, 0);
    }

    public List<Objeto> obtenerObjetos() {
        return Collections.unmodifiableList(new ArrayList<>(objetos.values()));
    }

    public int obtenerNumeroObjetos() {
        return objetos.size();
    }

    public int obtenerCantidadTotal() {
        int total = 0;
        for (int cantidad : cantidades.values()) {
            total += cantidad;
        }
        return total;
    }

    private void validarId(long idObjeto) {
        if (idObjeto <= 0) {
            throw new IllegalArgumentException("El identificador del objeto debe ser positivo.");
        }
    }
}
