package com.universidad.pedidos.service.envio;

import com.universidad.pedidos.domain.Pedido;
import org.springframework.stereotype.Component;

@Component
public class EnvioGratis implements EstrategiaEnvio {

    @Override
    public String tipoEnvio() {
        return "GRATIS";
    }

    @Override
    public double calcularCosto(Pedido pedido) {
        return 0;
    }
}
