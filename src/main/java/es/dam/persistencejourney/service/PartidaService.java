package es.dam.persistencejourney.service;

import java.util.List;
import java.util.Map;

import es.dam.persistencejourney.model.entity.Destino;
import es.dam.persistencejourney.model.entity.Dificultad;
import es.dam.persistencejourney.model.entity.Efecto;
import es.dam.persistencejourney.model.entity.EfectoObjeto;
import es.dam.persistencejourney.model.entity.EfectoReputacion;
import es.dam.persistencejourney.model.entity.EfectoSalud;
import es.dam.persistencejourney.model.entity.Escena;
import es.dam.persistencejourney.model.entity.EscenaTexto;
import es.dam.persistencejourney.model.entity.Idioma;
import es.dam.persistencejourney.model.entity.Objeto;
import es.dam.persistencejourney.model.entity.Opcion;
import es.dam.persistencejourney.model.entity.OpcionTexto;
import es.dam.persistencejourney.model.entity.Partida;
import es.dam.persistencejourney.model.entity.Personaje;
import es.dam.persistencejourney.model.entity.Reputacion;
import es.dam.persistencejourney.model.entity.TipoEscena;
import es.dam.persistencejourney.model.enums.OperacionObjeto;

/**
 * Crea partidas y proporciona el catálogo de escenas en memoria.
 */
public class PartidaService {

    private static final String TIPO_ESCENA_INICIAL = "Inicio";
    private static final String TIPO_ESCENA_GAMEOVER = "GameOver";

    private static final long ID_PARTIDA = 1L;

    private final Map<Long, Escena> escenas;

    public PartidaService() {
        this.escenas = crearEscenasIniciales();
    }

    public Map<Long, Escena> obtenerEscenas() {
        return escenas;
    }

    public Partida crearPartida(Dificultad dificultad, Personaje personaje) {
        return new Partida(ID_PARTIDA, dificultad, personaje, resolverIdEscenaInicial());
    }

    private long resolverIdEscenaInicial() {
        for (Escena escena : escenas.values()) {
            if (TIPO_ESCENA_INICIAL.equals(escena.getTipoEscena().getNombre())) {
                return escena.getId();
            }
        }
        throw new IllegalStateException("No existe ninguna escena de tipo " + TIPO_ESCENA_INICIAL + ".");
    }

    private Map<Long, Escena> crearEscenasIniciales() {
        TipoEscena narrativa = new TipoEscena(1, "Narrativa");
        TipoEscena victoria = new TipoEscena(2, "Victoria");
        TipoEscena derrota = new TipoEscena(3, "Derrota");
        TipoEscena inicio = new TipoEscena(4, TIPO_ESCENA_INICIAL);
        TipoEscena gameOver = new TipoEscena(5, TIPO_ESCENA_GAMEOVER);

        Objeto espada = new Objeto(1, "Espada", "Una espada oxidada");

        Efecto recogerEspada = new Efecto(1, "Recoger espada",
                new EfectoObjeto(espada, OperacionObjeto.RECOGER, 1),
                new EfectoSalud(5), new EfectoReputacion(Reputacion.BUENA));
        Efecto descansar = new Efecto(2, "Descansar", null, new EfectoSalud(10), null);
        Efecto ataqueLobo = new Efecto(3, "Luchar contra el lobo",
                new EfectoObjeto(espada, OperacionObjeto.USAR, 1),
                new EfectoSalud(-120), null);

        Opcion cogerEspada = crearOpcion(1, 2L, recogerEspada,
                "Coger la espada", "Recoges una espada oxidada.",
                "Take the sword", "You pick up a rusty sword.");
        Opcion seguirRio = crearOpcion(2, 3L, null,
                "Seguir el río", "Sigues el curso del río.",
                "Follow the river", "You follow the river.");
        Opcion descansarBosque = crearOpcion(3, 2L, descansar,
                "Descansar", "Recuperas algo de salud.",
                "Rest", "You recover some health.");

        Escena bosque = new Escena(1L, inicio,
                List.of(new EscenaTexto(Idioma.ESPANOL, "El bosque", "Despiertas en un bosque."),
                        new EscenaTexto(Idioma.INGLES, "The forest", "You wake up in a forest.")),
                List.of(cogerEspada, seguirRio, descansarBosque));

        Opcion lucharLobo = crearOpcion(4, 4L, ataqueLobo,
                "Luchar contra el lobo", "El lobo te supera.",
                "Fight the wolf", "The wolf overpowers you.");
        Opcion huir = crearOpcion(5, 3L, null,
                "Huir", "Escapas del lobo.",
                "Flee", "You escape from the wolf.");

        Escena claro = new Escena(2L, narrativa,
                List.of(new EscenaTexto(Idioma.ESPANOL, "El claro", "Un lobo bloquea el paso."),
                        new EscenaTexto(Idioma.INGLES, "The clearing", "A wolf blocks the way.")),
                List.of(lucharLobo, huir));

        Opcion entrarCueva = crearOpcion(6, 4L, null,
                "Entrar en la cueva", "La cueva parece segura.",
                "Enter the cave", "The cave seems safe.");
        Opcion descansarCueva = crearOpcion(7, 4L, descansar,
                "Descansar en la cueva", "Recuperas salud antes de continuar.",
                "Rest in the cave", "You recover health before continuing.");

        Escena camino = new Escena(3L, narrativa,
                List.of(new EscenaTexto(Idioma.ESPANOL, "El camino", "Llegas a una cueva."),
                        new EscenaTexto(Idioma.INGLES, "The path", "You reach a cave.")),
                List.of(entrarCueva, descansarCueva));

        Escena finalVictoria = new Escena(4L, victoria,
                List.of(new EscenaTexto(Idioma.ESPANOL, "Victoria", "Has completado la aventura."),
                        new EscenaTexto(Idioma.INGLES, "Victory", "You have completed the adventure.")),
                List.of());

        Escena finalDerrota = new Escena(5L, derrota,
                List.of(new EscenaTexto(Idioma.ESPANOL, "Derrota", "La aventura termina aquí."),
                        new EscenaTexto(Idioma.INGLES, "Defeat", "The adventure ends here.")),
                List.of());

        Escena finalGameOver = new Escena(6L, gameOver,
                List.of(new EscenaTexto(Idioma.ESPANOL, "Game Over", "Has perdido toda la salud."),
                        new EscenaTexto(Idioma.INGLES, "Game Over", "You have lost all health.")),
                List.of());

        return Map.of(1L, bosque, 2L, claro, 3L, camino,
                4L, finalVictoria, 5L, finalDerrota, 6L, finalGameOver);
    }

    private Opcion crearOpcion(long id, long idDestino, Efecto efecto,
                               String descripcionEspanol, String ayudaEspanol,
                               String descripcionIngles, String ayudaIngles) {
        Opcion opcion = new Opcion(id, new Destino(idDestino),
                List.of(new OpcionTexto(Idioma.ESPANOL, descripcionEspanol, ayudaEspanol),
                        new OpcionTexto(Idioma.INGLES, descripcionIngles, ayudaIngles)));
        opcion.establecerEfecto(efecto);
        return opcion;
    }
}
