package es.dam.persistencejourney.controller;

import java.util.List;

import es.dam.persistencejourney.model.entity.Dificultad;
import es.dam.persistencejourney.model.entity.Idioma;
import es.dam.persistencejourney.service.ConfiguracionService;
import es.dam.persistencejourney.view.MenuConfiguracionView;

/**
 * Permite cambiar el idioma de la aplicación; la dificultad se muestra pero no se modifica.
 */
public class MenuConfiguracionController {

    private final MenuConfiguracionView vista;
    private final ConfiguracionService configuracionService;

    public MenuConfiguracionController(MenuConfiguracionView vista,
                                       ConfiguracionService configuracionService) {
        if (vista == null || configuracionService == null) {
            throw new IllegalArgumentException("La vista y el servicio de configuración son obligatorios.");
        }
        this.vista = vista;
        this.configuracionService = configuracionService;
    }

    public void ejecutar(Dificultad dificultad) {
        if (dificultad == null) {
            throw new IllegalArgumentException("La dificultad es obligatoria.");
        }

        while (true) {
            List<Idioma> idiomas = configuracionService.obtenerIdiomas();
            vista.mostrarMenu(configuracionService.getIdioma(), idiomas, dificultad);
            String entrada = vista.leerOpcion();
            if (entrada == null || entrada.equals("0")) {
                return;
            }

            try {
                int seleccion = Integer.parseInt(entrada);
                if (seleccion >= 1 && seleccion <= idiomas.size()) {
                    Idioma idioma = idiomas.get(seleccion - 1);
                    configuracionService.setIdioma(idioma);
                    vista.mostrarMensaje("Idioma actualizado a " + idioma.getNombre() + ".");
                    return;
                }
            } catch (NumberFormatException e) {
                // Se informa del mismo modo que una opción fuera de rango.
            }

            vista.mostrarMensaje("Opción no válida. Introduce un número entre 1 y "
                    + idiomas.size() + " o 0 para volver.");
        }
    }
}
