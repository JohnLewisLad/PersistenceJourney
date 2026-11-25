package es.dam.persistencejourney.view;

/**
 * Vista del menú principal.
 */
public class MenuPrincipalView {

    private final Consola consola;

    public MenuPrincipalView(Consola consola) {
        this.consola = consola;
    }

    public void mostrarMenu() {
        consola.mostrar("");
        consola.mostrar("--- PersistenceJourney ---");
        consola.mostrar("1. Nueva partida");
        consola.mostrar("2. Cargar partida");
        consola.mostrar("3. Configuración");
        consola.mostrar("4. Créditos");
        consola.mostrar("5. Salir");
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
