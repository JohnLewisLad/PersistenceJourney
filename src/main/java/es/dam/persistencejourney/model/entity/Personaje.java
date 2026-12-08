package es.dam.persistencejourney.model.entity;

import es.dam.persistencejourney.model.condition.Condicion;
import es.dam.persistencejourney.model.enums.Caracteristica;

/**
 * Personaje jugador de la partida con sus datos descriptivos, su inventario y su condición.
 */
public class Personaje {

    private final long id;
    private String nombre;
    private String genero;
    private Caracteristica caracteristicaPredominante;
    private final Inventario inventario;
    private Condicion condicion;

    public Personaje(long id, String nombre, String genero, Caracteristica caracteristicaPredominante,
                     Inventario inventario, Condicion condicion) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador del personaje debe ser positivo.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del personaje es obligatorio.");
        }
        if (genero == null || genero.isBlank()) {
            throw new IllegalArgumentException("El género del personaje es obligatorio.");
        }
        if (caracteristicaPredominante == null) {
            throw new IllegalArgumentException("La característica predominante es obligatoria.");
        }
        if (inventario == null || condicion == null) {
            throw new IllegalArgumentException("El inventario y la condición son obligatorios.");
        }

        this.id = id;
        this.nombre = nombre;
        this.genero = genero;
        this.caracteristicaPredominante = caracteristicaPredominante;
        this.inventario = inventario;
        this.condicion = condicion;
    }

    public long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getGenero() {
        return genero;
    }

    public Caracteristica getCaracteristicaPredominante() {
        return caracteristicaPredominante;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public Condicion getCondicion() {
        return condicion;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del personaje es obligatorio.");
        }
        this.nombre = nombre;
    }

    public void setGenero(String genero) {
        if (genero == null || genero.isBlank()) {
            throw new IllegalArgumentException("El género del personaje es obligatorio.");
        }
        this.genero = genero;
    }

    public void setCaracteristicaPredominante(Caracteristica caracteristicaPredominante) {
        if (caracteristicaPredominante == null) {
            throw new IllegalArgumentException("La característica predominante es obligatoria.");
        }
        this.caracteristicaPredominante = caracteristicaPredominante;
    }

    public void setCondicion(Condicion condicion) {
        if (condicion == null) {
            throw new IllegalArgumentException("La condición es obligatoria.");
        }
        this.condicion = condicion;
    }
}
