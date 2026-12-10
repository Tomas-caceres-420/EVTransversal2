package org.example.modelo;

// C6 - Lista cerrada de estados, en orden estricto.
public enum EstadoOrden {
    INGRESADA("Ingresada"),
    EN_DIAGNOSTICO("En diagnostico"),
    REPARADA("Reparada"),
    ENTREGADA("Entregada");

    private final String texto;

    EstadoOrden(String texto) {
        this.texto = texto;
    }

    public String getTexto() {
        return texto;
    }

    // Devuelve el estado que sigue en el flujo. Si ya es el ultimo, devuelve null.
    public EstadoOrden siguiente() {
        if (this == INGRESADA) {
            return EN_DIAGNOSTICO;
        }
        if (this == EN_DIAGNOSTICO) {
            return REPARADA;
        }
        if (this == REPARADA) {
            return ENTREGADA;
        }
        return null;
    }
}
