package com.universidad.pedidos.service.envio;

import com.universidad.pedidos.domain.Pedido;
import org.springframework.stereotype.Component;

@Component
public class EnvioEstandar implements EstrategiaEnvio {

    @Override
    public String tipoEnvio() {
        return "ESTANDAR";
    }

    @Override
    public double calcularCosto(Pedido pedido) {
        return pedido.getTotal() > 50 ? 0 : 5.99;
    }
}
