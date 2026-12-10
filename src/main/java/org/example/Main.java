package org.example;

import org.example.excepciones.ValidacionException;
import org.example.modelo.EstadoOrden;
import org.example.servicio.Validador;

// ETAPA 1: solo probamos las validaciones y los estados.
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Prueba de validaciones ===");

        probarRut("12.345.678-5");
        probarRut("12345678-9");
        probarTelefono("987654321");
        probarTelefono("12345");
        probarCodigo("ORD-1024");
        probarCodigo("ORD-12");

        System.out.println();
        System.out.println("=== Flujo de estados ===");
        EstadoOrden estado = EstadoOrden.INGRESADA;
        while (estado != null) {
            System.out.println(estado.getTexto());
            estado = estado.siguiente();
        }
    }

    private static void probarRut(String rut) {
        try {
            System.out.println("RUT valido: " + Validador.validarRut(rut));
        } catch (ValidacionException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void probarTelefono(String tel) {
        try {
            System.out.println("Telefono valido: " + Validador.validarTelefono(tel));
        } catch (ValidacionException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void probarCodigo(String codigo) {
        try {
            System.out.println("Codigo valido: " + Validador.validarCodigo(codigo));
        } catch (ValidacionException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
