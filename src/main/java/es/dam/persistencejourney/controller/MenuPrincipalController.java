package es.dam.persistencejourney.controller;

import es.dam.persistencejourney.view.MenuPrincipalView;

/**
 * Controla el bucle del menú principal y las opciones seleccionadas.
 */
public class MenuPrincipalController {

    private final MenuPrincipalView vista;
    private final CreditosController creditosController;

    public MenuPrincipalController(MenuPrincipalView vista, CreditosController creditosController) {
        this.vista = vista;
        this.creditosController = creditosController;
    }

    public void ejecutar() {
        boolean salir = false;
        while (!salir) {
            vista.mostrarMenu();
            salir = procesarOpcion(vista.leerOpcion());
        }
    }

    private boolean procesarOpcion(String opcion) {
        if (opcion == null) {
            return true;
        }

        switch (opcion) {
            case "1":
                vista.mostrarMensaje("Nueva partida: pendiente de implementar.");
                return false;
            case "2":
                vista.mostrarMensaje("Cargar partida: pendiente de implementar.");
                return false;
            case "3":
                vista.mostrarMensaje("Configuración: pendiente de implementar.");
                return false;
            case "4":
                creditosController.mostrar();
                return false;
            case "5":
                vista.mostrarMensaje("Saliendo de PersistenceJourney.");
                return true;
            default:
                vista.mostrarMensaje("Opción no válida. Introduce un número del 1 al 5.");
                return false;
        }
    }
}
