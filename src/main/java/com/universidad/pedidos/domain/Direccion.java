package com.universidad.pedidos.domain;

public record Direccion(String calle, String ciudad, String codigoPostal) {

    public Direccion {
        validarTexto(calle, "Calle requerida");
        validarTexto(ciudad, "Ciudad requerida");
        validarTexto(codigoPostal, "Codigo postal requerido");
    }

    public String getCalle() {
        return calle;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    private static void validarTexto(String valor, String mensaje) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(mensaje);
        }
    }
}
