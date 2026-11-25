package es.dam.persistencejourney.service;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

import es.dam.persistencejourney.exception.CreditosException;
import es.dam.persistencejourney.persistence.xml.CreditosXMLParser;

/**
 * Suministra los créditos obtenidos del documento XML.
 */
public class CreditosService {

    private static final String ARCHIVO_CREDITOS = "creditos.xml";

    private final CreditosXMLParser parser;

    public CreditosService(CreditosXMLParser parser) {
        this.parser = parser;
    }

    public Map<String, List<String>> obtenerCreditos() throws CreditosException {
        InputStream entrada = getClass().getClassLoader().getResourceAsStream(ARCHIVO_CREDITOS);
        if (entrada == null) {
            throw new CreditosException("No se encontró el archivo creditos.xml.");
        }

        try (entrada) {
            return parser.parsear(entrada);
        } catch (IOException e) {
            throw new CreditosException("No se pudo cerrar el archivo de créditos.", e);
        }
    }
}
