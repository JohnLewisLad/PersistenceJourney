package es.dam.persistencejourney.model.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Registro cronológico de las escenas vistas y las opciones elegidas en una partida.
 */
public class Historial {

    private final List<Long> escenasVistas;
    private final List<Long> opcionesElegidas;

    public Historial() {
        this(List.of(), List.of());
    }

    public Historial(List<Long> escenasVistas, List<Long> opcionesElegidas) {
        if (escenasVistas == null || opcionesElegidas == null) {
            throw new IllegalArgumentException("Las colecciones del historial son obligatorias.");
        }

        for (long idEscena : escenasVistas) {
            validarId(idEscena, "El identificador de la escena debe ser positivo.");
        }
        for (long idOpcion : opcionesElegidas) {
            validarId(idOpcion, "El identificador de la opción debe ser positivo.");
        }

        this.escenasVistas = new ArrayList<>(escenasVistas);
        this.opcionesElegidas = new ArrayList<>(opcionesElegidas);
    }

    public List<Long> getEscenasVistas() {
        return Collections.unmodifiableList(new ArrayList<>(escenasVistas));
    }

    public List<Long> getOpcionesElegidas() {
        return Collections.unmodifiableList(new ArrayList<>(opcionesElegidas));
    }

    public void registrarEscenaVista(long idEscena) {
        validarId(idEscena, "El identificador de la escena debe ser positivo.");
        escenasVistas.add(idEscena);
    }

    public void registrarOpcionElegida(long idOpcion) {
        validarId(idOpcion, "El identificador de la opción debe ser positivo.");
        opcionesElegidas.add(idOpcion);
    }

    private void validarId(long id, String mensaje) {
        if (id <= 0) {
            throw new IllegalArgumentException(mensaje);
        }
    }
}
