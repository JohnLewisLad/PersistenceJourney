package es.dam.persistencejourney.view;

import java.util.List;
import java.util.Map;

/**
 * Presentación de los créditos por consola.
 */
public class CreditosView {

    private final Consola consola;

    public CreditosView(Consola consola) {
        this.consola = consola;
    }

    public void mostrarCreditos(Map<String, List<String>> creditos) {
        consola.mostrar("");
        consola.mostrar("=== Créditos ===");
        for (Map.Entry<String, List<String>> seccion : creditos.entrySet()) {
            consola.mostrar(seccion.getKey() + ":");
            for (String participante : seccion.getValue()) {
                consola.mostrar("  - " + participante);
            }
        }
    }

    public void mostrarError(String mensaje) {
        consola.mostrar("No se pudieron mostrar los créditos: " + mensaje);
    }
}
