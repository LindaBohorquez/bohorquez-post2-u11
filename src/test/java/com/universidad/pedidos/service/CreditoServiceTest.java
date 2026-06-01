package com.universidad.pedidos.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.universidad.pedidos.domain.Cliente;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CreditoServiceTest {

    @Autowired
    private CreditoService service;

    @Test
    void aprobarCreditoClienteNuloDebeRechazar() {
        assertThat(service.aprobarCredito(null, 1000)).isEqualTo("RECHAZADO");
    }

    @Test
    void aprobarCreditoClienteInactivoDebeRechazar() {
        Cliente cliente = new Cliente(false, 800, 5000);

        assertThat(service.aprobarCredito(cliente, 1000)).isEqualTo("RECHAZADO");
    }

    @Test
    void aprobarCreditoScoreBajoDebeRechazar() {
        Cliente cliente = new Cliente(true, 599, 5000);

        assertThat(service.aprobarCredito(cliente, 1000)).isEqualTo("RECHAZADO");
    }

    @Test
    void aprobarCreditoMontoNoPositivoDebeRechazar() {
        Cliente cliente = new Cliente(true, 700, 5000);

        assertThat(service.aprobarCredito(cliente, 0)).isEqualTo("RECHAZADO");
    }

    @Test
    void aprobarCreditoMontoMayorAlLimiteDebeRechazar() {
        Cliente cliente = new Cliente(true, 700, 5000);

        assertThat(service.aprobarCredito(cliente, 5001)).isEqualTo("RECHAZADO");
    }

    @Test
    void aprobarCreditoClienteElegibleDebeAprobar() {
        Cliente cliente = new Cliente(true, 700, 5000);

        assertThat(service.aprobarCredito(cliente, 3000)).isEqualTo("APROBADO");
    }
}
