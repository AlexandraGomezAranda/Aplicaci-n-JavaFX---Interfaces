package com.empresa.eventos;

/**
 * Launcher de la aplicación.
 * Esta clase intermedia es necesaria para poder empaquetar la aplicación
 * en un JAR ejecutable, ya que la clase principal del JAR no puede
 * extender directamente de javafx.application.Application.
 */
public class Launcher {

    public static void main(String[] args) {
        App.main(args);
    }
}