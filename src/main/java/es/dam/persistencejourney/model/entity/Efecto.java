package es.dam.persistencejourney.model.entity;

/**
 * Conjunto reutilizable de cambios: como máximo uno de objeto, uno de salud y uno de reputación.
 */
public class Efecto {

    private final long id;
    private String nombre;
    private EfectoObjeto cambioObjeto;
    private EfectoSalud cambioSalud;
    private EfectoReputacion cambioReputacion;

    public Efecto(long id, String nombre) {
        this(id, nombre, null, null, null);
    }

    public Efecto(long id, String nombre, EfectoObjeto cambioObjeto,
                  EfectoSalud cambioSalud, EfectoReputacion cambioReputacion) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador del efecto debe ser positivo.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del efecto es obligatorio.");
        }

        this.id = id;
        this.nombre = nombre;
        this.cambioObjeto = cambioObjeto;
        this.cambioSalud = cambioSalud;
        this.cambioReputacion = cambioReputacion;
    }

    public long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public EfectoObjeto getCambioObjeto() {
        return cambioObjeto;
    }

    public EfectoSalud getCambioSalud() {
        return cambioSalud;
    }

    public EfectoReputacion getCambioReputacion() {
        return cambioReputacion;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del efecto es obligatorio.");
        }
        this.nombre = nombre;
    }

    public void setCambioObjeto(EfectoObjeto cambioObjeto) {
        this.cambioObjeto = cambioObjeto;
    }

    public void setCambioSalud(EfectoSalud cambioSalud) {
        this.cambioSalud = cambioSalud;
    }

    public void setCambioReputacion(EfectoReputacion cambioReputacion) {
        this.cambioReputacion = cambioReputacion;
    }
}
