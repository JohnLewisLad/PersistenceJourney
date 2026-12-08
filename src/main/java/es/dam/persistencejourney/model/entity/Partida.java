package es.dam.persistencejourney.model.entity;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Estado de una partida de la novela interactiva.
 */
public class Partida {

    private final long id;
    private Dificultad dificultad;
    private Personaje personaje;
    private long idEscenaActual;
    private final Historial historial;
    private final Map<String, Integer> variables;
    private int escenasVistas;
    private int opcionesElegidas;
    private int objetosRecogidos;
    private int cambiosCondiciones;

    public Partida(long id, Dificultad dificultad, Personaje personaje, long idEscenaActual) {
        this(id, dificultad, personaje, idEscenaActual, new Historial(), Map.of(), 0, 0, 0, 0);
    }

    public Partida(long id, Dificultad dificultad, Personaje personaje, long idEscenaActual,
                   Historial historial, Map<String, Integer> variables, int escenasVistas,
                   int opcionesElegidas, int objetosRecogidos, int cambiosCondiciones) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador de la partida debe ser positivo.");
        }
        if (dificultad == null || personaje == null) {
            throw new IllegalArgumentException("La dificultad y el personaje son obligatorios.");
        }
        if (idEscenaActual <= 0) {
            throw new IllegalArgumentException("El identificador de la escena actual debe ser positivo.");
        }
        if (historial == null || variables == null) {
            throw new IllegalArgumentException("El historial y las variables son obligatorios.");
        }
        if (escenasVistas < 0 || opcionesElegidas < 0 || objetosRecogidos < 0 || cambiosCondiciones < 0) {
            throw new IllegalArgumentException("Los contadores de la partida no pueden ser negativos.");
        }

        this.id = id;
        this.dificultad = dificultad;
        this.personaje = personaje;
        this.idEscenaActual = idEscenaActual;
        this.historial = historial;
        this.variables = new HashMap<>(variables);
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

    public Map<String, Integer> getVariables() {
        return Collections.unmodifiableMap(new HashMap<>(variables));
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

    public void establecerVariable(String nombre, int valor) {
        validarTexto(nombre, "El nombre de la variable es obligatorio.");
        variables.put(nombre, valor);
    }

    public int obtenerVariable(String nombre) {
        validarTexto(nombre, "El nombre de la variable es obligatorio.");
        return variables.getOrDefault(nombre, 0);
    }

    public void registrarEscenaVista(long idEscena) {
        historial.registrarEscenaVista(idEscena);
        escenasVistas++;
    }

    public void registrarOpcionElegida(long idOpcion) {
        historial.registrarOpcionElegida(idOpcion);
        opcionesElegidas++;
    }

    public void registrarObjetoRecogido() {
        objetosRecogidos++;
    }

    public void registrarCambioCondicion() {
        cambiosCondiciones++;
    }

    private void validarTexto(String texto, String mensaje) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException(mensaje);
        }
    }
}
