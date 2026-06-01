package com.universidad.pedidos.service;

import com.universidad.pedidos.domain.Cliente;
import org.springframework.stereotype.Service;

@Service
public class CreditoService {

    private static final String APROBADO = "APROBADO";
    private static final String RECHAZADO = "RECHAZADO";

    public String aprobarCredito(Cliente cliente, double monto) {
        if (cliente == null) return RECHAZADO;
        if (!cliente.isActivo()) return RECHAZADO;
        if (cliente.getScore() < 600) return RECHAZADO;
        if (monto <= 0) return RECHAZADO;
        if (monto > cliente.getLimiteCredito()) return RECHAZADO;
        return APROBADO;
    }
}
