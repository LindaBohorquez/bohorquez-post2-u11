package com.universidad.pedidos.service.envio;

import com.universidad.pedidos.domain.Pedido;

public interface EstrategiaEnvio {

    double calcularCosto(Pedido pedido);
}
