package com.universidad.pedidos.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.universidad.pedidos.domain.Pedido;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class EnvioServiceTest {

    @Autowired
    private EnvioService service;

    @Test
    void calcularEnvioEstandarConTotalAltoDebeSerGratis() {
        Pedido pedido = new Pedido(1L, "Linda", 60.0);

        assertThat(service.calcularEnvio(pedido, "ESTANDAR")).isZero();
    }

    @Test
    void calcularEnvioEstandarConTotalBajoDebeCobrarTarifaBase() {
        Pedido pedido = new Pedido(1L, "Linda", 30.0);

        assertThat(service.calcularEnvio(pedido, "ESTANDAR")).isEqualTo(5.99);
    }

    @Test
    void calcularEnvioExpressDebeCobrarTarifaExpress() {
        Pedido pedido = new Pedido(1L, "Linda", 60.0);

        assertThat(service.calcularEnvio(pedido, "EXPRESS")).isEqualTo(12.99);
    }

    @Test
    void calcularEnvioMismoDiaDebeCobrarTarifaMismoDia() {
        Pedido pedido = new Pedido(1L, "Linda", 60.0);

        assertThat(service.calcularEnvio(pedido, "MISMO_DIA")).isEqualTo(24.99);
    }

    @Test
    void calcularEnvioGratisDebeSerCero() {
        Pedido pedido = new Pedido(1L, "Linda", 10.0);

        assertThat(service.calcularEnvio(pedido, "GRATIS")).isZero();
    }

    @Test
    void calcularEnvioDesconocidoDebeLanzarExcepcion() {
        Pedido pedido = new Pedido(1L, "Linda", 10.0);

        assertThatThrownBy(() -> service.calcularEnvio(pedido, "DRON"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Tipo de envio desconocido: DRON");
    }
}
