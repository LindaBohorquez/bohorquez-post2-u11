package com.universidad.pedidos.domain;

public enum MetodoPago {
    TARJETA(0),
    CONTRA_ENTREGA(5000),
    TRANSFERENCIA(-1000);

    private final double ajuste;

    MetodoPago(double ajuste) {
        this.ajuste = ajuste;
    }

    public double aplicarAjuste(double total) {
        return total + ajuste;
    }
}
