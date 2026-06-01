package com.universidad.pedidos.service.envio;

import com.universidad.pedidos.domain.Pedido;
import org.springframework.stereotype.Component;

@Component("EXPRESS")
public class EnvioExpress implements EstrategiaEnvio {

    @Override
    public double calcularCosto(Pedido pedido) {
        return 12.99;
    }
}
