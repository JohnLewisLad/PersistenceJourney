package es.dam.persistencejourney.model.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Estado de una partida de la novela interactiva.
 */
public class Partida {

    private final long id;
    private String nombreJugador;
    private long idEscenaActual;
    private final Inventario inventario;
    private final Map<String, Integer> variables;
    private final Set<String> eventosCompletados;
    private final List<String> historialDecisiones;

    public Partida(long id, String nombreJugador, long idEscenaActual) {
        this(id, nombreJugador, idEscenaActual, new Inventario(), Map.of(), Set.of(), List.of());
    }

    public Partida(long id, String nombreJugador, long idEscenaActual, Inventario inventario,
                   Map<String, Integer> variables, Set<String> eventosCompletados,
                   List<String> historialDecisiones) {
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador de la partida debe ser positivo.");
        }
        if (idEscenaActual <= 0) {
            throw new IllegalArgumentException("El identificador de la escena actual debe ser positivo.");
        }
        if (nombreJugador == null || nombreJugador.isBlank()) {
            throw new IllegalArgumentException("El nombre del jugador es obligatorio.");
        }
        if (inventario == null || variables == null || eventosCompletados == null || historialDecisiones == null) {
            throw new IllegalArgumentException("El inventario y las colecciones son obligatorios.");
        }

        this.id = id;
        this.nombreJugador = nombreJugador;
        this.idEscenaActual = idEscenaActual;
        this.inventario = inventario;
        this.variables = new HashMap<>(variables);
        this.eventosCompletados = new HashSet<>(eventosCompletados);
        this.historialDecisiones = new ArrayList<>(historialDecisiones);
    }

    public long getId() {
        return id;
    }

    public String getNombreJugador() {
        return nombreJugador;
    }

    public long getIdEscenaActual() {
        return idEscenaActual;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public Map<String, Integer> getVariables() {
        return Collections.unmodifiableMap(new HashMap<>(variables));
    }

    public Set<String> getEventosCompletados() {
        return Collections.unmodifiableSet(new HashSet<>(eventosCompletados));
    }

    public List<String> getHistorialDecisiones() {
        return Collections.unmodifiableList(new ArrayList<>(historialDecisiones));
    }

    public void setNombreJugador(String nombreJugador) {
        if (nombreJugador == null || nombreJugador.isBlank()) {
            throw new IllegalArgumentException("El nombre del jugador es obligatorio.");
        }
        this.nombreJugador = nombreJugador;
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

    public void marcarEventoCompletado(String idEvento) {
        validarTexto(idEvento, "El identificador del evento es obligatorio.");
        eventosCompletados.add(idEvento);
    }

    public void registrarDecision(String decision) {
        validarTexto(decision, "La decisión es obligatoria.");
        historialDecisiones.add(decision);
    }

    private void validarTexto(String texto, String mensaje) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException(mensaje);
        }
    }
}
