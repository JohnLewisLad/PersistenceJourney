package es.dam.persistencejourney.model.entity;

import java.time.Instant;

/**
 * Estado de una partida de la novela interactiva.
 */
public class Partida {

    private final long id;
    private Dificultad dificultad;
    private Personaje personaje;
    private long idEscenaActual;
    private final Historial historial;
    private int escenasVistas;
    private int opcionesElegidas;
    private int objetosRecogidos;
    private int cambiosCondiciones;

    public Partida(long id, Dificultad dificultad, Personaje personaje, long idEscenaActual) {
        this(id, dificultad, personaje, idEscenaActual, new Historial(), 0, 0, 0, 0);
    }

    public Partida(long id, Dificultad dificultad, Personaje personaje, long idEscenaActual,
                   Historial historial, int escenasVistas, int opcionesElegidas,
                   int objetosRecogidos, int cambiosCondiciones) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador de la partida debe ser positivo.");
        }
        if (dificultad == null || personaje == null) {
            throw new IllegalArgumentException("La dificultad y el personaje son obligatorios.");
        }
        if (idEscenaActual <= 0) {
            throw new IllegalArgumentException("El identificador de la escena actual debe ser positivo.");
        }
        if (historial == null) {
            throw new IllegalArgumentException("El historial es obligatorio.");
        }
        if (escenasVistas < 0 || opcionesElegidas < 0 || objetosRecogidos < 0 || cambiosCondiciones < 0) {
            throw new IllegalArgumentException("Los contadores de la partida no pueden ser negativos.");
        }

        this.id = id;
        this.dificultad = dificultad;
        this.personaje = personaje;
        this.idEscenaActual = idEscenaActual;
        this.historial = historial;
        this.escenasVistas = escenasVistas;
        this.opcionesElegidas = opcionesElegidas;
        this.objetosRecogidos = objetosRecogidos;
        this.cambiosCondiciones = cambiosCondiciones;
    }

    public long getId() {
        return id;
    }

    public Dificultad getDificultad() {
        return dificultad;
    }

    public Personaje getPersonaje() {
        return personaje;
    }

    public long getIdEscenaActual() {
        return idEscenaActual;
    }

    public Historial getHistorial() {
        return historial;
    }

    public int getEscenasVistas() {
        return escenasVistas;
    }

    public int getOpcionesElegidas() {
        return opcionesElegidas;
    }

    public int getObjetosRecogidos() {
        return objetosRecogidos;
    }

    public int getCambiosCondiciones() {
        return cambiosCondiciones;
    }

    public void setDificultad(Dificultad dificultad) {
        if (dificultad == null) {
            throw new IllegalArgumentException("La dificultad es obligatoria.");
        }
        this.dificultad = dificultad;
    }

    public void setPersonaje(Personaje personaje) {
        if (personaje == null) {
            throw new IllegalArgumentException("El personaje es obligatorio.");
        }
        this.personaje = personaje;
    }

    public void setIdEscenaActual(long idEscenaActual) {
        if (idEscenaActual <= 0) {
            throw new IllegalArgumentException("El identificador de la escena actual debe ser positivo.");
        }
        this.idEscenaActual = idEscenaActual;
    }

    public void registrarEscenaVista(long idEscena) {
        registrarEscenaVista(idEscena, Instant.now());
    }

    public void registrarEscenaVista(long idEscena, Instant fechaHora) {
        historial.registrarEscenaVista(idEscena, fechaHora);
        escenasVistas++;
    }

    public void registrarOpcionElegida(long idOpcion) {
        registrarOpcionElegida(idOpcion, Instant.now());
    }

    public void registrarOpcionElegida(long idOpcion, Instant fechaHora) {
        historial.registrarOpcionElegida(idOpcion, fechaHora);
        opcionesElegidas++;
    }

    public void registrarObjetoRecogido() {
        objetosRecogidos++;
    }

    public void registrarCambioCondicion() {
        cambiosCondiciones++;
    }
}
