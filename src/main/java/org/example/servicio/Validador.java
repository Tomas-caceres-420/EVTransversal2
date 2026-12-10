package org.example.servicio;

import org.example.excepciones.ValidacionException;

// Metodos estaticos de validacion (C7). Todos lanzan ValidacionException con un mensaje claro.
public class Validador {

    public static final int ANIO_MIN = 1990;
    public static final int ANIO_MAX = 2026;
    public static final int GARANTIA_MIN = 0;
    public static final int GARANTIA_MAX = 1095;

    // Texto obligatorio: no nulo, no vacio, no solo espacios. Devuelve el texto sin espacios sobrantes.
    public static String validarTextoObligatorio(String valor, String nombreCampo) throws ValidacionException {
        if (valor == null) {
            throw new ValidacionException("El campo '" + nombreCampo + "' es obligatorio.");
        }
        String limpio = valor.trim();
        if (limpio.length() == 0) {
            throw new ValidacionException("El campo '" + nombreCampo + "' no puede estar vacio ni tener solo espacios.");
        }
        return limpio;
    }

    // Rango entero (incluye los extremos)
    public static int validarRango(int valor, int minimo, int maximo, String nombreCampo) throws ValidacionException {
        if (valor < minimo || valor > maximo) {
            throw new ValidacionException("El campo '" + nombreCampo + "' debe estar entre " + minimo
                    + " y " + maximo + ". Valor recibido: " + valor + ".");
        }
        return valor;
    }

    // Lista cerrada: compara sin importar mayusculas y devuelve el texto oficial de la opcion.
    public static String validarOpcion(String valor, String[] opciones, String nombreCampo) throws ValidacionException {
        String limpio = validarTextoObligatorio(valor, nombreCampo);
        for (int i = 0; i < opciones.length; i++) {
            if (opciones[i].equalsIgnoreCase(limpio)) {
                return opciones[i];
            }
        }
        String lista = "";
        for (int i = 0; i < opciones.length; i++) {
            lista = lista + opciones[i];
            if (i < opciones.length - 1) {
                lista = lista + ", ";
            }
        }
        throw new ValidacionException("El campo '" + nombreCampo + "' debe ser una de estas opciones: " + lista + ".");
    }

    // C5 - Formato ORD-XXXX
    public static String validarCodigo(String codigo) throws ValidacionException {
        String limpio = validarTextoObligatorio(codigo, "codigo de orden").toUpperCase();
        if (limpio.matches("^ORD-\\d{4}$") == false) {
            throw new ValidacionException("El codigo de orden debe tener el formato ORD-XXXX con 4 digitos (ejemplo: ORD-1024).");
        }
        return limpio;
    }

    // Telefono: exactamente 9 digitos
    public static String validarTelefono(String telefono) throws ValidacionException {
        String limpio = validarTextoObligatorio(telefono, "telefono");
        if (limpio.matches("^\\d{9}$") == false) {
            throw new ValidacionException("El telefono debe tener exactamente 9 digitos numericos (ejemplo: 987654321).");
        }
        return limpio;
    }

    // RUT chileno con modulo 11. Acepta 12.345.678-5 o 12345678-5.
    // Devuelve el RUT normalizado: sin puntos, con guion y DV en mayuscula.
    public static String validarRut(String rut) throws ValidacionException {
        String limpio = validarTextoObligatorio(rut, "RUT");
        limpio = limpio.replace(".", "").toUpperCase();

        if (limpio.matches("^\\d{7,8}-[0-9K]$") == false) {
            throw new ValidacionException("El RUT no tiene un formato valido. Use 12.345.678-5 o 12345678-5.");
        }

        String cuerpo = limpio.substring(0, limpio.length() - 2);
        char dvIngresado = limpio.charAt(limpio.length() - 1);

        int suma = 0;
        int multiplicador = 2;
        for (int i = cuerpo.length() - 1; i >= 0; i--) {
            int digito = cuerpo.charAt(i) - '0';
            suma = suma + digito * multiplicador;
            multiplicador++;
            if (multiplicador > 7) {
                multiplicador = 2;
            }
        }
        int resto = 11 - (suma % 11);
        char dvCalculado;
        if (resto == 11) {
            dvCalculado = '0';
        } else if (resto == 10) {
            dvCalculado = 'K';
        } else {
            dvCalculado = (char) ('0' + resto);
        }

        if (dvIngresado != dvCalculado) {
            throw new ValidacionException("El digito verificador del RUT no es correcto.");
        }
        return limpio;
    }
}
