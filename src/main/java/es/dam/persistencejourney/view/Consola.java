package es.dam.persistencejourney.view;

import java.util.Scanner;

/**
 * Entrada y salida de consola centralizadas para toda la aplicación.
 */
public class Consola {

    private final Scanner scanner;

    public Consola() {
        this.scanner = new Scanner(System.in);
    }

    public void mostrar(String mensaje) {
        System.out.println(mensaje);
    }

    public String leerLinea() {
        if (!scanner.hasNextLine()) {
            return null;
        }
        return scanner.nextLine();
    }
}
