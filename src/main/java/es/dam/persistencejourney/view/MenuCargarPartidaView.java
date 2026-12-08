package es.dam.persistencejourney.view;

import java.util.List;

/**
 * Presentación por consola del menú de carga de partidas.
 */
public class MenuCargarPartidaView {

    private final Consola consola;

    public MenuCargarPartidaView(Consola consola) {
        this.consola = consola;
    }

    public void mostrarPartidas(List<String> archivos) {
        consola.mostrar("");
        consola.mostrar("--- Cargar partida ---");
        if (archivos.isEmpty()) {
            consola.mostrar("No existen partidas guardadas.");
        } else {
            for (int i = 0; i < archivos.size(); i++) {
                consola.mostrar((i + 1) + ". " + archivos.get(i));
            }
        }
        consola.mostrar("0. Volver");
        consola.mostrar("Introduce una opción:");
    }

    public String leerOpcion() {
        String opcion = consola.leerLinea();
        return opcion == null ? null : opcion.trim();
    }

    public void mostrarMensaje(String mensaje) {
        consola.mostrar(mensaje);
    }
}
