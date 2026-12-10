package org.example.modelo;

// C3 - Interfaz con el comportamiento comun: evaluar la garantia de una orden.
public interface EvaluadorGarantia {

    // true si todavia quedan dias de garantia
    boolean tieneGarantiaVigente();

    // texto resumen de la cobertura tecnica
    String obtenerResumenCobertura();
}
