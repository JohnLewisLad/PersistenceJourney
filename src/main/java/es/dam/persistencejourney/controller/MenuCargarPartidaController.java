package es.dam.persistencejourney.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

import es.dam.persistencejourney.view.MenuCargarPartidaView;

/**
 * Muestra las partidas guardadas disponibles. La carga real queda pendiente.
 */
public class MenuCargarPartidaController {

    private static final Path DIRECTORIO_PARTIDAS = Path.of("partidas");
    private static final String EXTENSION = ".sav";

    private final MenuCargarPartidaView vista;

    public MenuCargarPartidaController(MenuCargarPartidaView vista) {
        if (vista == null) {
            throw new IllegalArgumentException("La vista es obligatoria.");
        }
        this.vista = vista;
    }

    public void ejecutar() {
        List<String> archivos = listarPartidas();

        while (true) {
            vista.mostrarPartidas(archivos);
            String entrada = vista.leerOpcion();
            if (entrada == null || entrada.equals("0")) {
                return;
            }

            try {
                int seleccion = Integer.parseInt(entrada);
                if (seleccion >= 1 && seleccion <= archivos.size()) {
                    vista.mostrarMensaje("Carga de partidas: pendiente de implementar.");
                    return;
                }
            } catch (NumberFormatException e) {
                // Se informa del mismo modo que una opción fuera de rango.
            }

            vista.mostrarMensaje("Opción no válida. Introduce un número entre 1 y "
                    + archivos.size() + " o 0 para volver.");
        }
    }

    private List<String> listarPartidas() {
        if (!Files.isDirectory(DIRECTORIO_PARTIDAS)) {
            return List.of();
        }

        try (Stream<Path> rutas = Files.list(DIRECTORIO_PARTIDAS)) {
            return rutas.filter(Files::isRegularFile)
                    .map(ruta -> ruta.getFileName().toString())
                    .filter(nombre -> nombre.endsWith(EXTENSION))
                    .sorted()
                    .toList();
        } catch (IOException e) {
            return List.of();
        }
    }
}
