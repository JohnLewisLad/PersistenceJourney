package es.dam.persistencejourney.view;

import java.util.List;

import es.dam.persistencejourney.model.entity.Dificultad;
import es.dam.persistencejourney.model.entity.Idioma;

/**
 * Presentación por consola del menú de configuración.
 */
public class MenuConfiguracionView {

    private final Consola consola;

    public MenuConfiguracionView(Consola consola) {
        this.consola = consola;
    }

    public void mostrarMenu(Idioma idiomaActual, List<Idioma> idiomas, Dificultad dificultad) {
        consola.mostrar("");
        consola.mostrar("--- Configuración ---");
        consola.mostrar("Dificultad: " + dificultad.getNombre() + " (no modificable en esta fase)");
        consola.mostrar("Idioma actual: " + idiomaActual.getNombre());
        for (int i = 0; i < idiomas.size(); i++) {
            consola.mostrar((i + 1) + ". " + idiomas.get(i).getNombre());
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
