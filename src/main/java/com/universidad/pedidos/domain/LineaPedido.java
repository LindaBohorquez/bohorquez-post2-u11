package com.universidad.pedidos.domain;

import java.util.Objects;

public record LineaPedido(Long productoId, String productoNombre,
        double precioUnitario, Integer cantidad) {

    public LineaPedido {
        Objects.requireNonNull(productoId, "Producto requerido");
        validarTexto(productoNombre);
        validarPrecio(precioUnitario);
        validarCantidad(cantidad);
    }

    public Long getProductoId() {
        return productoId;
    }

    public String getProductoNombre() {
        return productoNombre;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double subtotal() {
        return precioUnitario * cantidad;
    }

    private static void validarTexto(String valor) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Nombre de producto requerido");
        }
    }

    private static void validarPrecio(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Precio invalido");
        }
    }

    private static void validarCantidad(Integer valor) {
        if (valor == null || valor <= 0) {
            throw new IllegalArgumentException("Cantidad invalida");
        }
    }
}
