package com.empresa.eventos;

import java.util.regex.Pattern;

/**
 * Clase utilitaria que valida los campos del formulario de reserva.
 * Se separa de la lógica de UI para poder testearla con JUnit
 * sin necesidad de arrancar JavaFX.
 */
public class Validador {

    // Patrón para correos del tipo XXXX@XXXX.es (al menos 1 caracter antes y después de @)
    private static final Pattern PATRON_CORREO =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.es$");

    /**
     * Comprueba que un texto no esté vacío ni sea null.
     */
    public static boolean campoNoVacio(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    /**
     * Comprueba que un correo electrónico tiene la estructura XXXX@XXXX.es
     */
    public static boolean correoValido(String correo) {
        if (correo == null) return false;
        return PATRON_CORREO.matcher(correo.trim()).matches();
    }

    /**
     * Valida que el número de acompañantes sea un entero >= 0.
     * Acepta cadenas como "0", "3", etc.
     */
    public static boolean numAcompanantesValido(String texto) {
        if (!campoNoVacio(texto)) return false;
        try {
            int valor = Integer.parseInt(texto.trim());
            return valor >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}