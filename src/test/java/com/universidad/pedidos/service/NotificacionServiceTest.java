package com.universidad.pedidos.service;

import static org.assertj.core.api.Assertions.assertThatCode;

import com.universidad.pedidos.domain.DatosCliente;
import com.universidad.pedidos.domain.Direccion;
import org.junit.jupiter.api.Test;

class NotificacionServiceTest {

    @Test
    void registraNotificacionSinErrores() {
        NotificacionService service = new NotificacionService();
        Direccion direccion = new Direccion("Calle 10", "Bogota", "110111");
        DatosCliente cliente = new DatosCliente("Linda", "linda@example.com", "300", direccion);

        assertThatCode(() -> service.notificarPedido(cliente, true)).doesNotThrowAnyException();
    }
}
