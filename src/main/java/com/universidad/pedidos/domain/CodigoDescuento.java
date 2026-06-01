package com.universidad.pedidos.domain;

import java.util.Objects;

public final class CodigoDescuento {

    private static final CodigoDescuento SIN_DESCUENTO = new CodigoDescuento("SIN_DESCUENTO", 0);

    private final String codigo;
    private final double porcentaje;

    private CodigoDescuento(String codigo, double porcentaje) {
        this.codigo = codigo;
        this.porcentaje = porcentaje;
    }

    public static CodigoDescuento sinDescuento() {
        return SIN_DESCUENTO;
    }

    public static CodigoDescuento desde(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            return sinDescuento();
        }
        return switch (codigo) {
            case "VIP10" -> new CodigoDescuento(codigo, 0.10);
            case "NEW20" -> new CodigoDescuento(codigo, 0.20);
            default -> throw new IllegalArgumentException("Codigo de descuento invalido");
        };
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPorcentaje() {
        return porcentaje;
    }

    public double aplicar(double total) {
        return total * (1 - porcentaje);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CodigoDescuento descuento)) {
            return false;
        }
        return Double.compare(porcentaje, descuento.porcentaje) == 0
                && codigo.equals(descuento.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo, porcentaje);
    }
}
