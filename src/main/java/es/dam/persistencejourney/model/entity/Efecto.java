package es.dam.persistencejourney.model.entity;

/**
 * Efecto que describe un cambio asociado a una opción.
 */
public class Efecto {

    private final TipoEfecto tipoEfecto;
    private final Objeto objeto;
    private final Reputacion reputacion;
    private final int valor;

    public Efecto(TipoEfecto tipoEfecto, Objeto objeto, Reputacion reputacion, int valor) {
        if (tipoEfecto == null) {
            throw new IllegalArgumentException("El tipo de efecto es obligatorio.");
        }

        this.tipoEfecto = tipoEfecto;
        this.objeto = objeto;
        this.reputacion = reputacion;
        this.valor = valor;
    }

    public Efecto(TipoEfecto tipoEfecto, int valor) {
        this(tipoEfecto, null, null, valor);
    }

    public Efecto(TipoEfecto tipoEfecto, Objeto objeto, int valor) {
        this(tipoEfecto, objeto, null, valor);
    }

    public Efecto(TipoEfecto tipoEfecto, Reputacion reputacion, int valor) {
        this(tipoEfecto, null, reputacion, valor);
    }

    public TipoEfecto getTipoEfecto() {
        return tipoEfecto;
    }

    public Objeto getObjeto() {
        return objeto;
    }

    public Reputacion getReputacion() {
        return reputacion;
    }

    public int getValor() {
        return valor;
    }
}
