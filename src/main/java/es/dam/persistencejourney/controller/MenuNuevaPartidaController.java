package es.dam.persistencejourney.controller;

import java.util.List;

import es.dam.persistencejourney.model.condition.Condicion;
import es.dam.persistencejourney.model.entity.Dificultad;
import es.dam.persistencejourney.model.entity.Inventario;
import es.dam.persistencejourney.model.entity.Partida;
import es.dam.persistencejourney.model.entity.Personaje;
import es.dam.persistencejourney.model.entity.Reputacion;
import es.dam.persistencejourney.model.enums.Caracteristica;
import es.dam.persistencejourney.service.ConfiguracionService;
import es.dam.persistencejourney.service.PartidaService;
import es.dam.persistencejourney.view.MenuNuevaPartidaView;

/**
 * Recoge los datos del jugador y crea una nueva partida.
 */
public class MenuNuevaPartidaController {

    private static final long ID_PERSONAJE = 1L;
    private static final int SALUD_INICIAL = 100;

    private final MenuNuevaPartidaView vista;
    private final PartidaService partidaService;

    public MenuNuevaPartidaController(MenuNuevaPartidaView vista, PartidaService partidaService) {
        if (vista == null || partidaService == null) {
            throw new IllegalArgumentException("La vista y el servicio de partidas son obligatorios.");
        }
        this.vista = vista;
        this.partidaService = partidaService;
    }

    /**
     * Crea una partida o devuelve {@code null} si el jugador cancela o la entrada termina.
     */
    public Partida crearPartida() {
        Dificultad dificultad = seleccionarDificultad();
        if (dificultad == null) {
            return null;
        }

        String nombre = leerTextoObligatorio(true);
        if (nombre == null) {
            return null;
        }

        String genero = leerTextoObligatorio(false);
        if (genero == null) {
            return null;
        }

        Caracteristica caracteristica = seleccionarCaracteristica();
        if (caracteristica == null) {
            return null;
        }

        Personaje personaje = new Personaje(ID_PERSONAJE, nombre, genero, caracteristica,
                new Inventario(), new Condicion(SALUD_INICIAL, Reputacion.NORMAL));
        return partidaService.crearPartida(dificultad, personaje);
    }

    private Dificultad seleccionarDificultad() {
        while (true) {
            vista.mostrarDificultades();
            String entrada = vista.leerLinea();
            if (entrada == null || entrada.equals("0")) {
                return null;
            }
            if (entrada.equals("1")) {
                return ConfiguracionService.DIFICULTAD_FACIL;
            }
            if (entrada.equals("2")) {
                return ConfiguracionService.DIFICULTAD_DIFICIL;
            }
            vista.mostrarMensaje("Opción no válida. Introduce 1, 2 o 0 para volver.");
        }
    }

    private String leerTextoObligatorio(boolean esNombre) {
        while (true) {
            if (esNombre) {
                vista.pedirNombre();
            } else {
                vista.pedirGenero();
            }
            String entrada = vista.leerLinea();
            if (entrada == null || entrada.equals("0")) {
                return null;
            }
            if (!entrada.isBlank()) {
                return entrada;
            }
            vista.mostrarMensaje("El dato es obligatorio. Inténtalo de nuevo o pulsa 0 para volver.");
        }
    }

    private Caracteristica seleccionarCaracteristica() {
        List<Caracteristica> caracteristicas = List.of(Caracteristica.values());
        while (true) {
            vista.mostrarCaracteristicas(caracteristicas);
            String entrada = vista.leerLinea();
            if (entrada == null || entrada.equals("0")) {
                return null;
            }
            try {
                int seleccion = Integer.parseInt(entrada);
                if (seleccion >= 1 && seleccion <= caracteristicas.size()) {
                    return caracteristicas.get(seleccion - 1);
                }
            } catch (NumberFormatException e) {
                // Se informa del mismo modo que una opción fuera de rango.
            }
            vista.mostrarMensaje("Opción no válida. Introduce un número entre 1 y "
                    + caracteristicas.size() + " o 0 para volver.");
        }
    }
}
