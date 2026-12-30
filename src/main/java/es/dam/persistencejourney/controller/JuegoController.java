package es.dam.persistencejourney.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import es.dam.persistencejourney.exception.TraduccionException;
import es.dam.persistencejourney.model.condition.Condicion;
import es.dam.persistencejourney.model.entity.Efecto;
import es.dam.persistencejourney.model.entity.EfectoObjeto;
import es.dam.persistencejourney.model.entity.Escena;
import es.dam.persistencejourney.model.entity.EscenaTexto;
import es.dam.persistencejourney.model.entity.Idioma;
import es.dam.persistencejourney.model.entity.Inventario;
import es.dam.persistencejourney.model.entity.Opcion;
import es.dam.persistencejourney.model.entity.OpcionTexto;
import es.dam.persistencejourney.model.entity.Partida;
import es.dam.persistencejourney.model.entity.Personaje;
import es.dam.persistencejourney.model.entity.Reputacion;
import es.dam.persistencejourney.model.enums.OperacionObjeto;
import es.dam.persistencejourney.view.JuegoView;

/**
 * Controla el bucle de juego: escena actual, opciones, efectos y transiciones.
 */
public class JuegoController {

    private static final long DIFICULTAD_FACIL_ID = 1L;
    private static final String TIPO_ESCENA_GAMEOVER = "GameOver";
    private static final int SELECCION_SALIR = -1;
    private static final int SELECCION_PAUSA = -2;

    /**
     * Resultado de una sesión de juego.
     */
    public enum ResultadoJuego {
        PAUSA,
        FIN,
        SALIR
    }

    private final JuegoView vista;
    private final Map<Long, Escena> escenas;

    public JuegoController(JuegoView vista, Map<Long, Escena> escenas) {
        if (vista == null || escenas == null) {
            throw new IllegalArgumentException("La vista y el catálogo de escenas son obligatorios.");
        }
        this.vista = vista;
        this.escenas = new HashMap<>(escenas);
    }

    public ResultadoJuego jugar(Partida partida, Idioma idioma) {
        return jugar(partida, idioma, false);
    }

    /**
     * Ejecuta el bucle de juego.
     *
     * @param reanudar {@code true} si la escena actual ya se había mostrado antes de pausar,
     *                 para no contabilizarla de nuevo.
     */
    public ResultadoJuego jugar(Partida partida, Idioma idioma, boolean reanudar) {
        if (partida == null || idioma == null) {
            throw new IllegalArgumentException("La partida y el idioma son obligatorios.");
        }

        Escena escena = escenas.get(partida.getIdEscenaActual());
        boolean registrarEscena = !reanudar;
        while (true) {
            if (escena == null) {
                vista.mostrarError("No existe la escena actual " + partida.getIdEscenaActual() + ".");
                return ResultadoJuego.FIN;
            }

            List<Opcion> opciones = filtrarOpcionesDisponibles(partida, escena.getOpciones());
            Idioma idiomaEscena;
            try {
                idiomaEscena = elegirIdiomaEscena(escena, opciones, idioma);
            } catch (TraduccionException e) {
                vista.mostrarError(e.getMessage());
                return ResultadoJuego.FIN;
            }

            if (!mostrarEscena(partida, escena, idiomaEscena, registrarEscena)) {
                return ResultadoJuego.FIN;
            }
            registrarEscena = true;

            if (opciones.isEmpty()) {
                vista.mostrarFin();
                return ResultadoJuego.FIN;
            }

            List<JuegoView.OpcionMostrada> opcionesMostradas = prepararOpciones(partida, opciones, idiomaEscena);
            if (opcionesMostradas == null) {
                return ResultadoJuego.FIN;
            }
            vista.mostrarOpciones(opcionesMostradas);

            int seleccion = leerSeleccion(opciones.size());
            if (seleccion == SELECCION_PAUSA) {
                return ResultadoJuego.PAUSA;
            }
            if (seleccion == SELECCION_SALIR) {
                return ResultadoJuego.SALIR;
            }

            Opcion elegida = opciones.get(seleccion - 1);
            partida.registrarOpcionElegida(elegida.getId());
            aplicarEfectos(partida, elegida);

            long idSiguiente;
            if (partida.getPersonaje().getCondicion().getSalud() <= 0) {
                try {
                    idSiguiente = resolverIdEscenaGameOver();
                } catch (IllegalStateException e) {
                    vista.mostrarError(e.getMessage());
                    return ResultadoJuego.FIN;
                }
            } else {
                idSiguiente = elegida.getDestino().getIdEscenaDestino();
            }
            partida.setIdEscenaActual(idSiguiente);
            escena = escenas.get(idSiguiente);
        }
    }

    private List<Opcion> filtrarOpcionesDisponibles(Partida partida, List<Opcion> opciones) {
        Inventario inventario = partida.getPersonaje().getInventario();
        Condicion condicion = partida.getPersonaje().getCondicion();
        List<Opcion> disponibles = new ArrayList<>();
        for (Opcion opcion : opciones) {
            if (opcion.esDisponible(inventario, condicion)) {
                disponibles.add(opcion);
            }
        }
        return disponibles;
    }

    private Idioma elegirIdiomaEscena(Escena escena, List<Opcion> opciones, Idioma idioma)
            throws TraduccionException {
        if (traduccionesCompletas(escena, opciones, idioma)) {
            return idioma;
        }

        if (!mismoIdioma(idioma, Idioma.ESPANOL)
                && traduccionesCompletas(escena, opciones, Idioma.ESPANOL)) {
            return Idioma.ESPANOL;
        }

        throw new TraduccionException("No hay traducción completa para la escena " + escena.getId()
                + " en el idioma " + idioma.getCodigo() + " ni en español.");
    }

    private boolean traduccionesCompletas(Escena escena, List<Opcion> opciones, Idioma idioma) {
        if (!escena.tieneTraduccion(idioma)) {
            return false;
        }
        for (Opcion opcion : opciones) {
            if (!opcion.tieneTraduccion(idioma)) {
                return false;
            }
        }
        return true;
    }

    private boolean mismoIdioma(Idioma primero, Idioma segundo) {
        return primero != null && segundo != null && primero.getId() == segundo.getId();
    }

    private boolean mostrarEscena(Partida partida, Escena escena, Idioma idioma, boolean registrar) {
        vista.mostrarEstado(partida.getPersonaje());
        try {
            EscenaTexto texto = escena.obtenerTraduccion(idioma);
            vista.mostrarEscena(texto.getTitulo(), texto.getDescripcion());
        } catch (TraduccionException e) {
            vista.mostrarError(e.getMessage());
            return false;
        }

        if (registrar) {
            partida.registrarEscenaVista(escena.getId());
        }
        return true;
    }

    private List<JuegoView.OpcionMostrada> prepararOpciones(Partida partida, List<Opcion> opciones,
                                                            Idioma idioma) {
        List<JuegoView.OpcionMostrada> mostradas = new ArrayList<>();
        boolean mostrarAyuda = partida.getDificultad().getId() == DIFICULTAD_FACIL_ID;

        for (int i = 0; i < opciones.size(); i++) {
            Opcion opcion = opciones.get(i);
            try {
                OpcionTexto texto = opcion.obtenerTraduccion(idioma);
                String ayuda = mostrarAyuda ? texto.getAyuda() : null;
                mostradas.add(new JuegoView.OpcionMostrada(i + 1, texto.getDescripcion(), ayuda));
            } catch (TraduccionException e) {
                vista.mostrarError(e.getMessage());
                return null;
            }
        }

        return mostradas;
    }

    private int leerSeleccion(int totalOpciones) {
        while (true) {
            String entrada = vista.leerOpcion();
            if (entrada == null) {
                return SELECCION_SALIR;
            }
            if (entrada.equalsIgnoreCase("P")) {
                return SELECCION_PAUSA;
            }

            try {
                int seleccion = Integer.parseInt(entrada);
                if (seleccion >= 1 && seleccion <= totalOpciones) {
                    return seleccion;
                }
            } catch (NumberFormatException e) {
                // Se informa del mismo modo que una opción fuera de rango.
            }

            vista.mostrarMensaje("Opción no válida. Introduce un número entre 1 y "
                    + totalOpciones + " o P para pausar.");
        }
    }

    private long resolverIdEscenaGameOver() {
        for (Escena escena : escenas.values()) {
            if (TIPO_ESCENA_GAMEOVER.equals(escena.getTipoEscena().getNombre())) {
                return escena.getId();
            }
        }
        throw new IllegalStateException("No existe ninguna escena de tipo " + TIPO_ESCENA_GAMEOVER + ".");
    }

    private void aplicarEfectos(Partida partida, Opcion opcion) {
        Efecto efecto = opcion.getEfecto();
        if (efecto == null) {
            return;
        }

        if (efecto.getCambioObjeto() != null) {
            aplicarCambioObjeto(partida, efecto.getCambioObjeto());
        }
        if (efecto.getCambioSalud() != null) {
            aplicarCambioSalud(partida, efecto.getCambioSalud().getVariacion());
        }
        if (efecto.getCambioReputacion() != null) {
            aplicarCambioReputacion(partida, efecto.getCambioReputacion().getReputacion());
        }
    }

    private void aplicarCambioObjeto(Partida partida, EfectoObjeto cambio) {
        Personaje personaje = partida.getPersonaje();
        for (int i = 0; i < cambio.getCantidad(); i++) {
            if (cambio.getOperacion() == OperacionObjeto.RECOGER) {
                personaje.getInventario().anadir(cambio.getObjeto());
                partida.registrarObjetoRecogido();
            } else {
                personaje.getInventario().eliminar(cambio.getObjeto().getId());
            }
        }
    }

    private void aplicarCambioSalud(Partida partida, int variacion) {
        Condicion condicion = partida.getPersonaje().getCondicion();
        int saludAnterior = condicion.getSalud();
        int saludNueva = Math.max(0, saludAnterior + variacion);
        if (saludNueva != saludAnterior) {
            condicion.setSalud(saludNueva);
            partida.registrarCambioCondicion();
        }
    }

    private void aplicarCambioReputacion(Partida partida, Reputacion reputacion) {
        Condicion condicion = partida.getPersonaje().getCondicion();
        Reputacion actual = condicion.getReputacion();
        if (actual == null || actual.getId() != reputacion.getId()) {
            condicion.setReputacion(reputacion);
            partida.registrarCambioCondicion();
        }
    }
}
