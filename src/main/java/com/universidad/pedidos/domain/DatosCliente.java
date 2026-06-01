package com.universidad.pedidos.domain;

import java.util.Objects;

public record DatosCliente(String nombre, String email, String telefono, Direccion direccion) {

    public DatosCliente {
        validarTexto(nombre, "Nombre requerido");
        validarEmail(email);
        validarTexto(telefono, "Telefono requerido");
        Objects.requireNonNull(direccion, "Direccion requerida");
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefono() {
        return telefono;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    private static void validarEmail(String valor) {
        if (valor == null || !valor.contains("@")) {
            throw new IllegalArgumentException("Email invalido");
        }
    }

    private static void validarTexto(String valor, String mensaje) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(mensaje);
        }
    }
}
