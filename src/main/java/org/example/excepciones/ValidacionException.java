package org.example.excepciones;

// Excepcion controlada que se lanza cuando un dato no cumple las reglas del sistema.
// El mensaje indica exactamente que campo hay que corregir.
public class ValidacionException extends Exception {

    public ValidacionException(String mensaje) {
        super(mensaje);
    }
}
