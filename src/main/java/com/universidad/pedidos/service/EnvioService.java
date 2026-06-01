package com.universidad.pedidos.service;

import com.universidad.pedidos.domain.Pedido;
import com.universidad.pedidos.service.envio.EstrategiaEnvio;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class EnvioService {

    private final Map<String, EstrategiaEnvio> estrategias;

    public EnvioService(Map<String, EstrategiaEnvio> estrategias) {
        this.estrategias = estrategias.values().stream()
                .collect(Collectors.toUnmodifiableMap(EstrategiaEnvio::tipoEnvio, Function.identity()));
    }

    public double calcularEnvio(Pedido pedido, String tipoEnvio) {
        return Optional.ofNullable(estrategias.get(tipoEnvio))
                .orElseThrow(() -> new IllegalArgumentException("Tipo de envio desconocido: " + tipoEnvio))
                .calcularCosto(pedido);
    }
}
