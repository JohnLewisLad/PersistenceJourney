package es.dam.persistencejourney.view;

import java.util.List;

import es.dam.persistencejourney.model.enums.Caracteristica;

/**
 * Presentación por consola del flujo de creación de una nueva partida.
 */
public class MenuNuevaPartidaView {

    private final Consola consola;

    public MenuNuevaPartidaView(Consola consola) {
        this.consola = consola;
    }

    public void mostrarDificultades() {
        consola.mostrar("");
        consola.mostrar("--- Nueva partida ---");
        consola.mostrar("Selecciona la dificultad:");
        consola.mostrar("1. Fácil (ayudas visibles)");
        consola.mostrar("2. Difícil (ayudas ocultas)");
        consola.mostrar("0. Volver");
        consola.mostrar("Introduce una opción:");
    }

    public void pedirNombre() {
        consola.mostrar("");
        consola.mostrar("Introduce el nombre del personaje (0 para volver):");
    }

    public void pedirGenero() {
        consola.mostrar("");
        consola.mostrar("Introduce el género del personaje (0 para volver):");
    }

    public void mostrarCaracteristicas(List<Caracteristica> caracteristicas) {
        consola.mostrar("");
        consola.mostrar("Selecciona la característica predominante:");
        for (int i = 0; i < caracteristicas.size(); i++) {
            consola.mostrar((i + 1) + ". " + caracteristicas.get(i));
        }
        consola.mostrar("0. Volver");
        consola.mostrar("Introduce una opción:");
    }

    public String leerLinea() {
        String linea = consola.leerLinea();
        return linea == null ? null : linea.trim();
    }

    public void mostrarMensaje(String mensaje) {
        consola.mostrar(mensaje);
    }
}
