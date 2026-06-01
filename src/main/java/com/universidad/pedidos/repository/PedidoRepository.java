package com.universidad.pedidos.repository;

import com.universidad.pedidos.domain.Pedido;
import com.universidad.pedidos.domain.Producto;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

@Repository
public class PedidoRepository {

    private final AtomicLong sequence = new AtomicLong(1);
    private final Map<Long, Producto> productos = new HashMap<>();
    private final Map<Long, Pedido> pedidos = new HashMap<>();

    public PedidoRepository() {
        productos.put(1L, new Producto(1L, "Teclado", 120000, 20));
        productos.put(2L, new Producto(2L, "Mouse", 80000, 30));
        productos.put(3L, new Producto(3L, "Monitor", 650000, 10));
    }

    public Producto findProductoById(Long id) {
        return productos.get(id);
    }

    public Pedido save(Pedido pedido) {
        pedido.setId(sequence.getAndIncrement());
        pedidos.put(pedido.getId(), pedido);
        return pedido;
    }

    public Optional<Pedido> findPedidoById(Long id) {
        return Optional.ofNullable(pedidos.get(id));
    }
}
