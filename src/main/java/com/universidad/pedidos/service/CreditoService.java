package com.universidad.pedidos.service;

import com.universidad.pedidos.domain.Cliente;
import org.springframework.stereotype.Service;

@Service
public class CreditoService {

    public String aprobarCredito(Cliente cliente, double monto) {
        if (cliente != null) {
            if (cliente.isActivo()) {
                if (cliente.getScore() >= 600) {
                    if (monto > 0) {
                        if (monto <= cliente.getLimiteCredito()) {
                            return "APROBADO";
                        }
                    }
                }
            }
        }
        return "RECHAZADO";
    }
}
