package es.dam.persistencejourney.view;

import java.util.List;

import es.dam.persistencejourney.model.entity.Objeto;
import es.dam.persistencejourney.model.entity.Personaje;

/**
 * Presentación por consola del estado del personaje, la escena y sus opciones.
 */
public class JuegoView {

    private final Consola consola;

    public JuegoView(Consola consola) {
        this.consola = consola;
    }

    public void mostrarEstado(Personaje personaje) {
        consola.mostrar("");
        consola.mostrar("--- Estado del personaje ---");
        consola.mostrar("Nombre: " + personaje.getNombre());
        consola.mostrar("Género: " + personaje.getGenero());
        consola.mostrar("Característica: " + personaje.getCaracteristicaPredominante());
        consola.mostrar("Salud: " + personaje.getCondicion().getSalud());
        consola.mostrar("Reputación: " + personaje.getCondicion().getReputacion().getNombre());

        List<Objeto> objetos = personaje.getInventario().obtenerObjetos();
        if (objetos.isEmpty()) {
            consola.mostrar("Inventario: vacío");
            return;
        }

        consola.mostrar("Inventario:");
        for (Objeto objeto : objetos) {
            int cantidad = personaje.getInventario().obtenerCantidad(objeto.getId());
            consola.mostrar("  - " + objeto.getNombre() + " x" + cantidad);
        }
    }

    public void mostrarEscena(String titulo, String descripcion) {
        consola.mostrar("");
        consola.mostrar("=== " + titulo + " ===");
        consola.mostrar(descripcion);
    }

    public void mostrarOpciones(List<OpcionMostrada> opciones) {
        consola.mostrar("");
        consola.mostrar("Opciones:");
        for (OpcionMostrada opcion : opciones) {
            StringBuilder linea = new StringBuilder();
            linea.append(opcion.numero()).append(". ").append(opcion.descripcion());
            if (opcion.ayuda() != null && !opcion.ayuda().isBlank()) {
                linea.append(" (Ayuda: ").append(opcion.ayuda()).append(")");
            }
            consola.mostrar(linea.toString());
        }
    }

    public String leerOpcion() {
        consola.mostrar("Elige una opción (P para pausa):");
        String linea = consola.leerLinea();
        return linea == null ? null : linea.trim();
    }

    public void mostrarMensaje(String mensaje) {
        consola.mostrar(mensaje);
    }

    public void mostrarError(String mensaje) {
        consola.mostrar("Error: " + mensaje);
    }

    public void mostrarFin() {
        consola.mostrar("");
        consola.mostrar("Fin de la partida.");
    }

    /**
     * Datos ya preparados por el controlador para representar una opción.
     */
    public record OpcionMostrada(int numero, String descripcion, String ayuda) {
    }
}
