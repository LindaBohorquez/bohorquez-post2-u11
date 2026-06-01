package com.universidad.pedidos.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import com.universidad.pedidos.domain.CodigoDescuento;
import com.universidad.pedidos.domain.DatosCliente;
import com.universidad.pedidos.domain.Direccion;
import com.universidad.pedidos.domain.LineaPedido;
import com.universidad.pedidos.domain.MetodoPago;
import com.universidad.pedidos.repository.PedidoRepository;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PedidoServiceTest {

    private PedidoRepository repo;
    private NotificacionService notificacionService;
    private PedidoService pedidoService;

    @BeforeEach
    void setUp() {
        repo = new PedidoRepository();
        notificacionService = mock(NotificacionService.class);
        pedidoService = new PedidoService(repo, notificacionService);
    }

    @Test
    void procesaPedidoValidoConDescuento() {
        DatosCliente cliente = clienteValido();
        LineaPedido teclado = pedidoService.crearLinea(1L, 2);
        LineaPedido mouse = pedidoService.crearLinea(2L, 1);

        String respuesta = pedidoService.procesarPedido(9L, cliente, List.of(teclado, mouse),
                MetodoPago.TRANSFERENCIA, true, CodigoDescuento.desde("VIP10"));

        assertThat(respuesta).isEqualTo("OK_1");
        assertThat(repo.findPedidoById(1L)).hasValueSatisfying(pedido ->
                assertThat(pedido.getTotal()).isEqualTo(296100));
        verify(notificacionService).notificarPedido(cliente, true);
    }

    @Test
    void rechazaClienteSinId() {
        DatosCliente cliente = clienteValido();
        List<LineaPedido> lineas = List.of(pedidoService.crearLinea(1L, 1));
        CodigoDescuento descuento = CodigoDescuento.sinDescuento();

        assertThatThrownBy(() -> pedidoService.procesarPedido(null, cliente,
                lineas, MetodoPago.TARJETA, false, descuento))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Cliente requerido");
    }

    @Test
    void rechazaPedidoSinLineas() {
        DatosCliente cliente = clienteValido();
        List<LineaPedido> lineas = List.of();
        CodigoDescuento descuento = CodigoDescuento.sinDescuento();

        assertThatThrownBy(() -> pedidoService.procesarPedido(1L, cliente,
                lineas, MetodoPago.TARJETA, false, descuento))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("El pedido debe tener lineas");
    }

    @Test
    void rechazaProductoInexistente() {
        assertThatThrownBy(() -> pedidoService.crearLinea(99L, 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Producto no encontrado");
    }

    @Test
    void validaValueObjectsDelCliente() {
        Direccion direccion = new Direccion("Calle 1", "Bogota", "110111");

        assertThatThrownBy(() -> new DatosCliente("", "linda@mail.com", "300", direccion))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Nombre requerido");

        assertThatThrownBy(() -> new DatosCliente("Linda", "correo-invalido", "300", direccion))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Email invalido");
    }

    @Test
    void validaLineaPedido() {
        assertThatThrownBy(() -> new LineaPedido(1L, "Mouse", 0, 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Precio invalido");

        assertThatThrownBy(() -> new LineaPedido(1L, "Mouse", 80000, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Cantidad invalida");
    }

    private DatosCliente clienteValido() {
        Direccion direccion = new Direccion("Calle 1 # 2-3", "Bogota", "110111");
        return new DatosCliente("Linda Bohorquez", "linda@example.com", "3001234567", direccion);
    }
}
