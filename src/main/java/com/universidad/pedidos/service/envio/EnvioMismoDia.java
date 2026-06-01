package com.universidad.pedidos.service.envio;

import com.universidad.pedidos.domain.Pedido;
import org.springframework.stereotype.Component;

@Component
public class EnvioMismoDia implements EstrategiaEnvio {

    @Override
    public String tipoEnvio() {
        return "MISMO_DIA";
    }

    @Override
    public double calcularCosto(Pedido pedido) {
        return 24.99;
    }
}
