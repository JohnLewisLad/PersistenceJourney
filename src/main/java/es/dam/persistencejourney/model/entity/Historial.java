package es.dam.persistencejourney.model.entity;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Registro cronológico de las escenas vistas y las opciones elegidas en una partida.
 */
public class Historial {

    /**
     * Entrada del historial con la marca de tiempo UTC en que se produjo.
     */
    public record Entrada(long id, Instant fechaHora) {
        public Entrada {
            if (id <= 0) {
                throw new IllegalArgumentException("El identificador debe ser positivo.");
            }
            if (fechaHora == null) {
                throw new IllegalArgumentException("La marca de tiempo es obligatoria.");
            }
        }
    }

    private final List<Entrada> escenasVistas;
    private final List<Entrada> opcionesElegidas;

    public Historial() {
        this(List.of(), List.of());
    }

    public Historial(List<Entrada> escenasVistas, List<Entrada> opcionesElegidas) {
        if (escenasVistas == null || opcionesElegidas == null) {
            throw new IllegalArgumentException("Las colecciones del historial son obligatorias.");
        }

        this.escenasVistas = new ArrayList<>(escenasVistas);
        this.opcionesElegidas = new ArrayList<>(opcionesElegidas);
    }

    public List<Entrada> getEscenasVistas() {
        return Collections.unmodifiableList(new ArrayList<>(escenasVistas));
    }

    public List<Entrada> getOpcionesElegidas() {
        return Collections.unmodifiableList(new ArrayList<>(opcionesElegidas));
    }

    public void registrarEscenaVista(long idEscena) {
        registrarEscenaVista(idEscena, Instant.now());
    }

    public void registrarEscenaVista(long idEscena, Instant fechaHora) {
        escenasVistas.add(new Entrada(idEscena, fechaHora));
    }

    public void registrarOpcionElegida(long idOpcion) {
        registrarOpcionElegida(idOpcion, Instant.now());
    }

    public void registrarOpcionElegida(long idOpcion, Instant fechaHora) {
        opcionesElegidas.add(new Entrada(idOpcion, fechaHora));
    }
}
