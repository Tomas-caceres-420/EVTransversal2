package org.example.modelo;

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
