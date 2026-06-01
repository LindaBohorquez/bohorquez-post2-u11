package com.universidad.pedidos.service.envio;

import com.universidad.pedidos.domain.Pedido;
import org.springframework.stereotype.Component;

@Component
public class EnvioExpress implements EstrategiaEnvio {

    @Override
    public String tipoEnvio() {
        return "EXPRESS";
    }

    @Override
    public double calcularCosto(Pedido pedido) {
        return 12.99;
    }
}
