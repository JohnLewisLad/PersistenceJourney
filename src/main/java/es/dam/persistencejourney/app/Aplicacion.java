package es.dam.persistencejourney.app;

import es.dam.persistencejourney.controller.CreditosController;
import es.dam.persistencejourney.controller.MenuPrincipalController;
import es.dam.persistencejourney.persistence.xml.CreditosXMLParser;
import es.dam.persistencejourney.service.CreditosService;
import es.dam.persistencejourney.view.Consola;
import es.dam.persistencejourney.view.CreditosView;
import es.dam.persistencejourney.view.MenuPrincipalView;

/**
 * Crea y conecta los elementos necesarios para mostrar el menú principal.
 */
public class Aplicacion {

    public void iniciar() {
        Consola consola = new Consola();
        CreditosXMLParser parser = new CreditosXMLParser();
        CreditosService servicio = new CreditosService(parser);
        CreditosView vistaCreditos = new CreditosView(consola);
        CreditosController controladorCreditos = new CreditosController(servicio, vistaCreditos);

        MenuPrincipalView vista = new MenuPrincipalView(consola);
        MenuPrincipalController controlador = new MenuPrincipalController(vista, controladorCreditos);
        controlador.ejecutar();
    }
}
