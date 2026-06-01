package com.universidad.pedidos.domain;

public class Cliente {

    private final boolean activo;
    private final int score;
    private final double limiteCredito;

    public Cliente(boolean activo, int score, double limiteCredito) {
        this.activo = activo;
        this.score = score;
        this.limiteCredito = limiteCredito;
    }

    public boolean isActivo() {
        return activo;
    }

    public int getScore() {
        return score;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }
}
