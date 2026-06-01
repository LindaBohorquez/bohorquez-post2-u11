package com.universidad.pedidos.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class ValueObjectTest {

    @Test
    void direccionExponeSusDatos() {
        Direccion direccion = new Direccion("Calle 10", "Bogota", "110111");

        assertThat(direccion.getCalle()).isEqualTo("Calle 10");
        assertThat(direccion.getCiudad()).isEqualTo("Bogota");
        assertThat(direccion.getCodigoPostal()).isEqualTo("110111");
    }

    @Test
    void direccionValidaCamposObligatorios() {
        assertThatThrownBy(() -> new Direccion("", "Bogota", "110111"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Calle requerida");

        assertThatThrownBy(() -> new Direccion("Calle 10", "", "110111"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Ciudad requerida");

        assertThatThrownBy(() -> new Direccion("Calle 10", "Bogota", ""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Codigo postal requerido");
    }

    @Test
    void datosClienteExponeSusDatos() {
        Direccion direccion = new Direccion("Calle 10", "Bogota", "110111");
        DatosCliente cliente = new DatosCliente("Linda", "linda@example.com", "300", direccion);

        assertThat(cliente.getNombre()).isEqualTo("Linda");
        assertThat(cliente.getEmail()).isEqualTo("linda@example.com");
        assertThat(cliente.getTelefono()).isEqualTo("300");
        assertThat(cliente.getDireccion()).isEqualTo(direccion);
    }

    @Test
    void datosClienteValidaCamposObligatorios() {
        Direccion direccion = new Direccion("Calle 10", "Bogota", "110111");

        assertThatThrownBy(() -> new DatosCliente("Linda", "linda@example.com", "", direccion))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Telefono requerido");

        assertThatThrownBy(() -> new DatosCliente("Linda", "linda@example.com", "300", null))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("Direccion requerida");
    }

    @Test
    void lineaPedidoCalculaSubtotalYExponeDatos() {
        LineaPedido linea = new LineaPedido(1L, "Mouse", 80000, 2);

        assertThat(linea.getProductoId()).isEqualTo(1L);
        assertThat(linea.getProductoNombre()).isEqualTo("Mouse");
        assertThat(linea.getPrecioUnitario()).isEqualTo(80000);
        assertThat(linea.getCantidad()).isEqualTo(2);
        assertThat(linea.subtotal()).isEqualTo(160000);
    }

    @Test
    void lineaPedidoValidaCamposObligatorios() {
        assertThatThrownBy(() -> new LineaPedido(null, "Mouse", 80000, 1))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("Producto requerido");

        assertThatThrownBy(() -> new LineaPedido(1L, "", 80000, 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Nombre de producto requerido");
    }

    @Test
    void codigoDescuentoAplicaPorcentajes() {
        assertThat(CodigoDescuento.desde("VIP10").aplicar(100000)).isEqualTo(90000);
        assertThat(CodigoDescuento.desde("NEW20").aplicar(100000)).isEqualTo(80000);
        assertThat(CodigoDescuento.sinDescuento().aplicar(100000)).isEqualTo(100000);
        assertThat(CodigoDescuento.desde(null)).isEqualTo(CodigoDescuento.sinDescuento());
    }

    @Test
    void codigoDescuentoRechazaValoresDesconocidos() {
        assertThatThrownBy(() -> CodigoDescuento.desde("NO_EXISTE"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Codigo de descuento invalido");
    }

    @Test
    void metodoPagoAplicaAjustes() {
        assertThat(MetodoPago.TARJETA.aplicarAjuste(100000)).isEqualTo(100000);
        assertThat(MetodoPago.CONTRA_ENTREGA.aplicarAjuste(100000)).isEqualTo(105000);
        assertThat(MetodoPago.TRANSFERENCIA.aplicarAjuste(100000)).isEqualTo(99000);
    }
}
