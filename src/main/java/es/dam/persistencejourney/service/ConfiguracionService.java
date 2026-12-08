package es.dam.persistencejourney.service;

import java.util.List;

import es.dam.persistencejourney.model.entity.Dificultad;
import es.dam.persistencejourney.model.entity.Idioma;

/**
 * Mantiene la configuración de la aplicación en memoria.
 *
 * <p>La lectura y escritura de {@code configuracion.json} con FasterXML Jackson
 * se incorporará en una fase posterior. Mientras tanto, los valores por defecto
 * son dificultad FÁCIL e idioma ES (Español).</p>
 */
public class ConfiguracionService {

    public static final Dificultad DIFICULTAD_FACIL = new Dificultad(1L, "FÁCIL");
    public static final Dificultad DIFICULTAD_DIFICIL = new Dificultad(2L, "DIFÍCIL");

    private static final List<Idioma> IDIOMAS = List.of(Idioma.ESPANOL, Idioma.INGLES);

    private Idioma idioma;
    private Dificultad dificultad;

    public ConfiguracionService() {
        this.idioma = Idioma.ESPANOL;
        this.dificultad = DIFICULTAD_FACIL;
    }

    public Idioma getIdioma() {
        return idioma;
    }

    public void setIdioma(Idioma idioma) {
        if (idioma == null) {
            throw new IllegalArgumentException("El idioma es obligatorio.");
        }
        if (!IDIOMAS.contains(idioma)) {
            throw new IllegalArgumentException("El idioma " + idioma.getCodigo() + " no está disponible.");
        }
        this.idioma = idioma;
    }

    public Dificultad getDificultad() {
        return dificultad;
    }

    public void setDificultad(Dificultad dificultad) {
        if (dificultad == null) {
            throw new IllegalArgumentException("La dificultad es obligatoria.");
        }
        this.dificultad = dificultad;
    }

    public List<Idioma> obtenerIdiomas() {
        return IDIOMAS;
    }
}
