package com.universidad.pedidos.service.envio;

import com.universidad.pedidos.domain.Pedido;

public interface EstrategiaEnvio {

    String tipoEnvio();

    double calcularCosto(Pedido pedido);
}
