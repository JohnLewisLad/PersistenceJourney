package es.dam.persistencejourney.app;

import es.dam.persistencejourney.controller.CreditosController;
import es.dam.persistencejourney.controller.JuegoController;
import es.dam.persistencejourney.controller.MenuCargarPartidaController;
import es.dam.persistencejourney.controller.MenuConfiguracionController;
import es.dam.persistencejourney.controller.MenuNuevaPartidaController;
import es.dam.persistencejourney.controller.MenuPausaController;
import es.dam.persistencejourney.controller.MenuPrincipalController;
import es.dam.persistencejourney.persistence.xml.CreditosXMLParser;
import es.dam.persistencejourney.service.ConfiguracionService;
import es.dam.persistencejourney.service.CreditosService;
import es.dam.persistencejourney.service.PartidaService;
import es.dam.persistencejourney.view.Consola;
import es.dam.persistencejourney.view.CreditosView;
import es.dam.persistencejourney.view.JuegoView;
import es.dam.persistencejourney.view.MenuCargarPartidaView;
import es.dam.persistencejourney.view.MenuConfiguracionView;
import es.dam.persistencejourney.view.MenuNuevaPartidaView;
import es.dam.persistencejourney.view.MenuPausaView;
import es.dam.persistencejourney.view.MenuPrincipalView;

/**
 * Crea y conecta los elementos necesarios para ejecutar la aplicación.
 */
public class Aplicacion {

    public void iniciar() {
        Consola consola = new Consola();

        CreditosXMLParser parser = new CreditosXMLParser();
        CreditosService creditosService = new CreditosService(parser);
        CreditosView vistaCreditos = new CreditosView(consola);
        CreditosController controladorCreditos = new CreditosController(creditosService, vistaCreditos);

        ConfiguracionService configuracionService = new ConfiguracionService();
        PartidaService partidaService = new PartidaService();

        JuegoView vistaJuego = new JuegoView(consola);
        JuegoController controladorJuego = new JuegoController(vistaJuego, partidaService.obtenerEscenas());

        MenuConfiguracionView vistaConfiguracion = new MenuConfiguracionView(consola);
        MenuConfiguracionController controladorConfiguracion =
                new MenuConfiguracionController(vistaConfiguracion, configuracionService);

        MenuPausaView vistaPausa = new MenuPausaView(consola);
        MenuPausaController controladorPausa =
                new MenuPausaController(vistaPausa, controladorConfiguracion);

        MenuNuevaPartidaView vistaNuevaPartida = new MenuNuevaPartidaView(consola);
        MenuNuevaPartidaController controladorNuevaPartida =
                new MenuNuevaPartidaController(vistaNuevaPartida, partidaService);

        MenuCargarPartidaView vistaCargarPartida = new MenuCargarPartidaView(consola);
        MenuCargarPartidaController controladorCargarPartida =
                new MenuCargarPartidaController(vistaCargarPartida);

        MenuPrincipalView vista = new MenuPrincipalView(consola);
        MenuPrincipalController controlador = new MenuPrincipalController(vista,
                controladorCreditos, controladorNuevaPartida, controladorCargarPartida,
                controladorConfiguracion, controladorJuego, controladorPausa, configuracionService);
        controlador.ejecutar();
    }
}
