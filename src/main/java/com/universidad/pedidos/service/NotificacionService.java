package com.universidad.pedidos.service;

import com.universidad.pedidos.domain.DatosCliente;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class NotificacionService {

    private static final Logger LOGGER = LoggerFactory.getLogger(NotificacionService.class);

    public void notificarPedido(DatosCliente cliente, boolean urgente) {
        LOGGER.info("Pedido registrado para {}. Urgente: {}", cliente.getEmail(), urgente);
    }
}
