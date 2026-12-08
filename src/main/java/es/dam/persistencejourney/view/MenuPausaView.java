package es.dam.persistencejourney.view;

/**
 * Presentación por consola del menú de pausa durante una partida.
 */
public class MenuPausaView {

    private final Consola consola;

    public MenuPausaView(Consola consola) {
        this.consola = consola;
    }

    public void mostrarMenu() {
        consola.mostrar("");
        consola.mostrar("--- Partida en pausa ---");
        consola.mostrar("1. Reanudar");
        consola.mostrar("2. Guardar partida");
        consola.mostrar("3. Configuración");
        consola.mostrar("4. Salir al menú principal");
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
