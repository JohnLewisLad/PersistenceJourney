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
import es.dam.persistencejourney.model.entity.OpcionCondicionObjeto;
import es.dam.persistencejourney.model.entity.OpcionCondicionReputacion;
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
        Objeto llave = new Objeto(2, "Llave", "Una llave pequeña y brillante");

        Efecto recogerEspada = new Efecto(1, "Recoger espada",
                new EfectoObjeto(espada, OperacionObjeto.RECOGER, 1), null, null);
        Efecto descansar = new Efecto(2, "Descansar", null, new EfectoSalud(10), null);
        Efecto ataqueLobo = new Efecto(3, "Luchar contra el lobo",
                new EfectoObjeto(espada, OperacionObjeto.USAR, 1),
                new EfectoSalud(-120), null);
        Efecto recogerLlave = new Efecto(4, "Recoger llave",
                new EfectoObjeto(llave, OperacionObjeto.RECOGER, 1), null, null);
        Efecto hablarSabio = new Efecto(5, "Hablar con el sabio",
                null, null, new EfectoReputacion(Reputacion.BUENA));
        Efecto atacarSabio = new Efecto(6, "Atacar al sabio",
                null, null, new EfectoReputacion(Reputacion.MALA));

        Opcion cogerEspada = crearOpcion(1, 2L, recogerEspada,
                "Coger la espada", "Recoges una espada oxidada.",
                "Take the sword", "You pick up a rusty sword.");
        Opcion seguirRio = crearOpcion(2, 7L, null,
                "Seguir el río", "Sigues el curso del río.",
                "Follow the river", "You follow the river.");

        Escena bosque = new Escena(1L, inicio,
                List.of(new EscenaTexto(Idioma.ESPANOL, "El bosque", "Despiertas en un bosque."),
                        new EscenaTexto(Idioma.INGLES, "The forest", "You wake up in a forest.")),
                List.of(cogerEspada, seguirRio));

        Opcion lucharLobo = crearOpcion(3, 4L, ataqueLobo,
                "Luchar contra el lobo", "El lobo te supera.",
                "Fight the wolf", "The wolf overpowers you.");
        Opcion huir = crearOpcion(4, 3L, null,
                "Huir", "Escapas del lobo.",
                "Flee", "You escape from the wolf.");

        Escena claro = new Escena(2L, narrativa,
                List.of(new EscenaTexto(Idioma.ESPANOL, "El claro", "Un lobo bloquea el paso."),
                        new EscenaTexto(Idioma.INGLES, "The clearing", "A wolf blocks the way.")),
                List.of(lucharLobo, huir));

        Opcion recogerLlaveOpcion = crearOpcion(9, 3L, recogerLlave,
                "Recoger la llave", "Guardas la llave en tu bolsillo.",
                "Take the key", "You put the key in your pocket.");
        Opcion dejarLlave = crearOpcion(10, 3L, null,
                "Seguir sin la llave", "Dejas la llave sobre las piedras.",
                "Leave the key", "You leave the key on the stones.");
        Opcion descansarOrilla = crearOpcion(11, 3L, descansar,
                "Descansar", "Recuperas algo de salud junto al río.",
                "Rest", "You recover some health by the river.");

        Escena orilla = new Escena(7L, narrativa,
                List.of(new EscenaTexto(Idioma.ESPANOL, "La orilla del río",
                                "Junto al río ves brillar una llave sobre las piedras."),
                        new EscenaTexto(Idioma.INGLES, "The riverbank",
                                "Beside the river you notice a key glinting on the stones.")),
                List.of(recogerLlaveOpcion, dejarLlave, descansarOrilla));

        Opcion descansarCueva = crearOpcion(5, 8L, descansar,
                "Descansar en la cueva", "Recuperas salud antes de continuar.",
                "Rest in the cave", "You recover health before continuing.");
        Opcion abrirCofre = crearOpcion(6, 9L, null,
                "Abrir el cofre", "Necesitas la llave.",
                "Open the chest", "You need the key.",
                List.of(new OpcionCondicionObjeto(6, llave, 1)), null);
        Opcion hablarSabioOpcion = crearOpcion(7, 8L, hablarSabio,
                "Hablar con el sabio", "El sabio te da su bendición.",
                "Talk to the sage", "The sage gives you his blessing.");
        Opcion atacarSabioOpcion = crearOpcion(8, 8L, atacarSabio,
                "Atacar al sabio", "Necesitas la espada.",
                "Attack the sage", "You need the sword.",
                List.of(new OpcionCondicionObjeto(8, espada, 1)), null);

        Escena cueva = new Escena(3L, narrativa,
                List.of(new EscenaTexto(Idioma.ESPANOL, "La cueva",
                                "En la cueva hay un cofre cerrado y un sabio junto al fuego."),
                        new EscenaTexto(Idioma.INGLES, "The cave",
                                "Inside the cave there is a locked chest and a sage by the fire.")),
                List.of(descansarCueva, abrirCofre, hablarSabioOpcion, atacarSabioOpcion));

        Opcion entrarConHonores = crearOpcion(12, 4L, null,
                "Entrar con honores", "La ciudad te recibe con honores.",
                "Enter with honors", "The city welcomes you with honors.",
                List.of(), new OpcionCondicionReputacion(12, Reputacion.BUENA));
        Opcion entrarSinIncidentes = crearOpcion(13, 4L, null,
                "Entrar sin incidentes", "Entras en la ciudad sin llamar la atención.",
                "Enter quietly", "You enter the city unnoticed.",
                List.of(), new OpcionCondicionReputacion(13, Reputacion.NORMAL));
        Opcion nieganEntrada = crearOpcion(14, 5L, null,
                "Te niegan la entrada", "Tu mala reputación precede a tu llegada.",
                "They deny you entry", "Your bad reputation precedes you.",
                List.of(), new OpcionCondicionReputacion(14, Reputacion.MALA));

        Escena ciudad = new Escena(8L, narrativa,
                List.of(new EscenaTexto(Idioma.ESPANOL, "La ciudad",
                                "Sales de la cueva y llegas a las puertas de la ciudad."),
                        new EscenaTexto(Idioma.INGLES, "The city",
                                "You leave the cave and reach the city gates.")),
                List.of(entrarConHonores, entrarSinIncidentes, nieganEntrada));

        Escena finalVictoria = new Escena(4L, victoria,
                List.of(new EscenaTexto(Idioma.ESPANOL, "Victoria", "Has llegado a la ciudad y completado la aventura."),
                        new EscenaTexto(Idioma.INGLES, "Victory", "You reached the city and completed the adventure.")),
                List.of());

        Escena finalDerrota = new Escena(5L, derrota,
                List.of(new EscenaTexto(Idioma.ESPANOL, "Derrota", "La ciudad te cierra las puertas por tu mala reputación."),
                        new EscenaTexto(Idioma.INGLES, "Defeat", "The city shuts its gates on you due to your bad reputation.")),
                List.of());

        Escena finalVictoriaCofre = new Escena(9L, victoria,
                List.of(new EscenaTexto(Idioma.ESPANOL, "Victoria del cofre", "Has abierto el cofre y encontrado el tesoro."),
                        new EscenaTexto(Idioma.INGLES, "Chest victory", "You opened the chest and found the treasure.")),
                List.of());

        Escena finalGameOver = new Escena(6L, gameOver,
                List.of(new EscenaTexto(Idioma.ESPANOL, "Game Over", "Has perdido toda la salud."),
                        new EscenaTexto(Idioma.INGLES, "Game Over", "You have lost all health.")),
                List.of());

        return Map.of(1L, bosque, 2L, claro, 3L, cueva, 4L, finalVictoria,
                5L, finalDerrota, 6L, finalGameOver, 7L, orilla, 8L, ciudad, 9L, finalVictoriaCofre);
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

    private Opcion crearOpcion(long id, long idDestino, Efecto efecto,
                               String descripcionEspanol, String ayudaEspanol,
                               String descripcionIngles, String ayudaIngles,
                               List<OpcionCondicionObjeto> condicionesObjeto,
                               OpcionCondicionReputacion condicionReputacion) {
        Opcion opcion = crearOpcion(id, idDestino, efecto,
                descripcionEspanol, ayudaEspanol, descripcionIngles, ayudaIngles);
        for (OpcionCondicionObjeto condicion : condicionesObjeto) {
            opcion.anadirCondicionObjeto(condicion);
        }
        opcion.establecerCondicionReputacion(condicionReputacion);
        return opcion;
    }
}
