package es.dam.persistencejourney.controller;

import es.dam.persistencejourney.model.entity.Partida;
import es.dam.persistencejourney.service.ConfiguracionService;
import es.dam.persistencejourney.view.MenuPrincipalView;

/**
 * Controla el bucle del menú principal y las opciones seleccionadas.
 */
public class MenuPrincipalController {

    private final MenuPrincipalView vista;
    private final CreditosController creditosController;
    private final MenuNuevaPartidaController nuevaPartidaController;
    private final MenuCargarPartidaController cargarPartidaController;
    private final MenuConfiguracionController configuracionController;
    private final JuegoController juegoController;
    private final MenuPausaController menuPausaController;
    private final ConfiguracionService configuracionService;

    public MenuPrincipalController(MenuPrincipalView vista,
                                   CreditosController creditosController,
                                   MenuNuevaPartidaController nuevaPartidaController,
                                   MenuCargarPartidaController cargarPartidaController,
                                   MenuConfiguracionController configuracionController,
                                   JuegoController juegoController,
                                   MenuPausaController menuPausaController,
                                   ConfiguracionService configuracionService) {
        this.vista = vista;
        this.creditosController = creditosController;
        this.nuevaPartidaController = nuevaPartidaController;
        this.cargarPartidaController = cargarPartidaController;
        this.configuracionController = configuracionController;
        this.juegoController = juegoController;
        this.menuPausaController = menuPausaController;
        this.configuracionService = configuracionService;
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
                iniciarNuevaPartida();
                return false;
            case "2":
                cargarPartidaController.ejecutar();
                return false;
            case "3":
                configuracionController.ejecutar(configuracionService.getDificultad());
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

    private void iniciarNuevaPartida() {
        Partida partida = nuevaPartidaController.crearPartida();
        if (partida != null) {
            jugar(partida);
        }
    }

    private void jugar(Partida partida) {
        boolean reanudar = false;
        while (true) {
            JuegoController.ResultadoJuego resultado =
                    juegoController.jugar(partida, configuracionService.getIdioma(), reanudar);
            if (resultado != JuegoController.ResultadoJuego.PAUSA) {
                return;
            }

            if (!menuPausaController.ejecutar(partida)) {
                return;
            }
            reanudar = true;
        }
    }
}
