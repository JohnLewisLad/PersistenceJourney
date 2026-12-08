package es.dam.persistencejourney.controller;

import es.dam.persistencejourney.model.entity.Partida;
import es.dam.persistencejourney.view.MenuPausaView;

/**
 * Controla el menú de pausa de una partida en curso.
 */
public class MenuPausaController {

    private final MenuPausaView vista;
    private final MenuConfiguracionController configuracionController;

    public MenuPausaController(MenuPausaView vista,
                               MenuConfiguracionController configuracionController) {
        if (vista == null || configuracionController == null) {
            throw new IllegalArgumentException("La vista y el controlador de configuración son obligatorios.");
        }
        this.vista = vista;
        this.configuracionController = configuracionController;
    }

    /**
     * Muestra el menú de pausa hasta que el jugador reanuda o abandona la partida.
     *
     * @return {@code true} si debe reanudarse la partida; {@code false} si se vuelve al menú principal.
     */
    public boolean ejecutar(Partida partida) {
        if (partida == null) {
            throw new IllegalArgumentException("La partida es obligatoria.");
        }

        while (true) {
            vista.mostrarMenu();
            String entrada = vista.leerOpcion();
            if (entrada == null) {
                return false;
            }

            switch (entrada) {
                case "1":
                    return true;
                case "2":
                    vista.mostrarMensaje("Guardar partida: pendiente de implementar.");
                    break;
                case "3":
                    configuracionController.ejecutar(partida.getDificultad());
                    break;
                case "4":
                    vista.mostrarMensaje("Partida abandonada. Volviendo al menú principal.");
                    return false;
                default:
                    vista.mostrarMensaje("Opción no válida. Introduce un número del 1 al 4.");
                    break;
            }
        }
    }
}
