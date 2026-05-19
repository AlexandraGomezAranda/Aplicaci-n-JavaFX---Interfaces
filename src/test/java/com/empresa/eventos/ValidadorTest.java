package com.empresa.eventos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Validador.
 * Verifican que la validación de campos vacíos y formato de correo
 * funcionan tal y como se documenta en la memoria.
 */
class ValidadorTest {

    // -------- Campo no vacío --------

    @Test
    void campoNoVacio_textoValido() {
        assertTrue(Validador.campoNoVacio("Sandra"));
    }

    @Test
    void campoNoVacio_textoConEspacios_seConsideraVacio() {
        assertFalse(Validador.campoNoVacio("   "));
    }

    @Test
    void campoNoVacio_textoNull_devuelveFalse() {
        assertFalse(Validador.campoNoVacio(null));
    }

    @Test
    void campoNoVacio_cadenaVacia_devuelveFalse() {
        assertFalse(Validador.campoNoVacio(""));
    }

    // -------- Formato de correo XXXX@XXXX.es --------

    @Test
    void correoValido_formatoCorrecto() {
        assertTrue(Validador.correoValido("sandra@empresa.es"));
    }

    @Test
    void correoValido_formatoCorrectoConPunto() {
        assertTrue(Validador.correoValido("sandra.lopez@empresa.es"));
    }

    @Test
    void correoInvalido_sinArroba() {
        assertFalse(Validador.correoValido("sandraempresa.es"));
    }

    @Test
    void correoInvalido_dominioNoEs() {
        assertFalse(Validador.correoValido("sandra@empresa.com"));
    }

    @Test
    void correoInvalido_null() {
        assertFalse(Validador.correoValido(null));
    }

    @Test
    void correoInvalido_vacio() {
        assertFalse(Validador.correoValido(""));
    }

    // -------- Número de acompañantes --------

    @Test
    void acompanantes_cero_valido() {
        assertTrue(Validador.numAcompanantesValido("0"));
    }

    @Test
    void acompanantes_positivo_valido() {
        assertTrue(Validador.numAcompanantesValido("5"));
    }

    @Test
    void acompanantes_negativo_invalido() {
        assertFalse(Validador.numAcompanantesValido("-1"));
    }

    @Test
    void acompanantes_noNumerico_invalido() {
        assertFalse(Validador.numAcompanantesValido("dos"));
    }

    @Test
    void acompanantes_vacio_invalido() {
        assertFalse(Validador.numAcompanantesValido(""));
    }
}