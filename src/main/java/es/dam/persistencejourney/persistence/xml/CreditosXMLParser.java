package es.dam.persistencejourney.persistence.xml;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.jdom2.Element;
import org.jdom2.JDOMException;
import org.jdom2.input.SAXBuilder;

import es.dam.persistencejourney.exception.CreditosException;

/**
 * Lee e interpreta el documento XML de créditos.
 */
public class CreditosXMLParser {

    public Map<String, List<String>> parsear(InputStream entrada) throws CreditosException {
        if (entrada == null) {
            throw new CreditosException("No se encontró el archivo creditos.xml.");
        }

        SAXBuilder constructor = new SAXBuilder();
        Element raiz;
        try {
            // Se prohíbe DTD para evitar entidades externas en el documento.
            constructor.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            raiz = constructor.build(entrada).getRootElement();
        } catch (JDOMException e) {
            throw new CreditosException("El XML de créditos no está bien formado.", e);
        } catch (IOException e) {
            throw new CreditosException("No se pudo leer el XML de créditos.", e);
        }

        if (!"creditos".equals(raiz.getName())) {
            throw new CreditosException("El XML de créditos no tiene la estructura esperada.");
        }

        Map<String, List<String>> creditos = new LinkedHashMap<>();
        for (Element seccion : raiz.getChildren("seccion")) {
            String nombre = seccion.getAttributeValue("nombre");
            if (nombre == null || nombre.isBlank()) {
                throw new CreditosException("Hay una sección de créditos sin nombre.");
            }

            List<String> participantes = new ArrayList<>();
            for (Element persona : seccion.getChildren("persona")) {
                String valor = persona.getTextTrim();
                if (valor.isEmpty()) {
                    throw new CreditosException("Hay un participante sin nombre en los créditos.");
                }
                participantes.add(valor);
            }
            creditos.put(nombre, participantes);
        }
        return creditos;
    }
}
