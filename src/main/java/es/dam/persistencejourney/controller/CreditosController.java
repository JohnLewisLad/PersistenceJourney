package es.dam.persistencejourney.controller;

import java.util.List;
import java.util.Map;

import es.dam.persistencejourney.exception.CreditosException;
import es.dam.persistencejourney.service.CreditosService;
import es.dam.persistencejourney.view.CreditosView;

/**
 * Coordina la lectura de los créditos y su presentación.
 */
public class CreditosController {

    private final CreditosService servicio;
    private final CreditosView vista;

    public CreditosController(CreditosService servicio, CreditosView vista) {
        this.servicio = servicio;
        this.vista = vista;
    }

    public void mostrar() {
        try {
            Map<String, List<String>> creditos = servicio.obtenerCreditos();
            vista.mostrarCreditos(creditos);
        } catch (CreditosException e) {
            vista.mostrarError(e.getMessage());
        }
    }
}
